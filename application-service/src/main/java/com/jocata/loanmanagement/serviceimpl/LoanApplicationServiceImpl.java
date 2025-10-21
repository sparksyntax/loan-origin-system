package com.jocata.loanmanagement.serviceimpl;

import com.jocata.loanmanagement.request.LoanApplicationRequest;
import com.jocata.loanmanagement.dao.ApplicantDetailDao;
import com.jocata.loanmanagement.dao.LoanApplicationDao;
import com.jocata.loanmanagement.dto.ApplicantDetailDto;
import com.jocata.loanmanagement.dto.UserDto;
import com.jocata.loanmanagement.entity.ApplicantDetailEntity;
import com.jocata.loanmanagement.entity.LoanApplicationEntity;
import com.jocata.loanmanagement.entity.UserEntity;
import com.jocata.loanmanagement.service.LoanApplicationService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;
import java.util.Map;

@Service
public class LoanApplicationServiceImpl implements LoanApplicationService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ModelMapper modelMapper = new ModelMapper();

    @Autowired
    private ApplicantDetailDao applicantDetailDao;

    @Autowired
    private LoanApplicationDao loanApplicationDao;

    private static final String PAN_URL = "http://localhost:8080/pan/getPanDetails/{panNumber}";
    private static final String AADHAAR_URL = "http://localhost:8081/aadhaar/{aadhaarNo}";
    private static final String USER_SERVICE_URL = "http://localhost:8090/users/createUser";
    private static final String APPLICANT_URL = "http://localhost:8090/applicants/create";
    private static final String CIBIL_URL = "http://localhost:8091/api/getCibilRequest";

    @Override
    public UserDto createLoanApplication(LoanApplicationRequest request) {

        String normalizedPan = request.getPanNumber() != null
                ? request.getPanNumber().replaceAll("[^A-Za-z0-9]", "").toUpperCase()
                : null;

        Map<String, Object> pan = restTemplate.getForObject(PAN_URL, Map.class, normalizedPan);
        if (pan == null || !(Boolean) pan.get("status")) {
            throw new RuntimeException("PAN is not ACTIVE");
        }

        Map<String, Object> aadhaar = restTemplate.getForObject(AADHAAR_URL, Map.class, request.getAadhaarNumber());
        if (aadhaar == null) {
            throw new RuntimeException("Aadhaar not found");
        }

        String panFirstName = (String) pan.get("firstName");
        String panLastName = (String) pan.get("lastName");
        String aadhaarName = (String) aadhaar.get("name");
        if (!(panFirstName + " " + panLastName).equalsIgnoreCase(aadhaarName)) {
            throw new RuntimeException("Name mismatch between PAN and Aadhaar");
        }

        UserDto user = new UserDto();
        user.setFullName(aadhaarName);
        user.setEmail((String) aadhaar.get("email"));
        user.setMobile((String) aadhaar.get("mobile"));
        user.setPassword("defaultPassword");
        user.setRole("APPLICANT");
        user.setCreatedAt(new Date());
        user.setLoanApplications(Collections.emptyList());
        user.setApplicantDetail(new ApplicantDetailDto());

        UserDto createdUser = restTemplate.postForObject(USER_SERVICE_URL, user, UserDto.class);

        ApplicantDetailDto dto = new ApplicantDetailDto();
        dto.setApplicantId(createdUser.getUserId());

        Map<String, Object> address = (Map<String, Object>) aadhaar.get("address");
        Map<String, Object> nestedAddress = (Map<String, Object>) address.get("Address");
        dto.setAddress(
                (String) nestedAddress.get("addressLine1") + " " + (String) nestedAddress.get("addressLine2")
        );
        dto.setCity((String) address.get("city"));
        dto.setState((String) address.get("state"));
        dto.setPincode((String) address.get("pinCode"));
        dto.setDob((Date) aadhaar.get("dob"));
        dto.setAnnualIncome(BigDecimal.TEN);
        dto.setEmploymentType("salaried");

        ApplicantDetailEntity entity = modelMapper.map(dto, ApplicantDetailEntity.class);
        applicantDetailDao.save(entity);

        Integer creditScore = restTemplate.getForObject(CIBIL_URL, Integer.class, normalizedPan);
        if (creditScore == null) {
            throw new RuntimeException("Unable to fetch credit score");
        }

        String creditRating;
        if (creditScore >= 750) {
            creditRating = "excellent";
        } else if (creditScore >= 700) {
            creditRating = "good";
        } else if (creditScore >= 650) {
            creditRating = "fair";
        } else if (creditScore >= 600) {
            creditRating = "poor";
        } else {
            creditRating = "bad";
        }

        LoanApplicationEntity loan = new LoanApplicationEntity();
        loan.setApplicant(modelMapper.map(createdUser, UserEntity.class));
        loan.setCreatedAt(new Date());
        loan.setAmount(loan.getAmount());
        loan.setLoanType(loan.getLoanType());
        loan.setTenureMonths(loan.getTenureMonths());
        loan.setCreditScore(creditScore);
        loan.setCreditRating(LoanApplicationEntity.CreditRating.valueOf(creditRating));
        loan.setStatus(LoanApplicationEntity.LoanStatus.pending);

        loanApplicationDao.save(loan);

        return createdUser;
    }
}

