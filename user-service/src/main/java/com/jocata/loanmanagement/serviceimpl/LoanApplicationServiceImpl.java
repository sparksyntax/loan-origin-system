package com.jocata.loanmanagement.serviceimpl;

import com.jocata.loanmanagement.dao.LoanApplicationDao;
import com.jocata.loanmanagement.dto.LoanApplicationDto;
import com.jocata.loanmanagement.entity.LoanApplicationEntity;
import com.jocata.loanmanagement.entity.UserEntity;
import com.jocata.loanmanagement.service.LoanApplicationService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoanApplicationServiceImpl implements LoanApplicationService {

    @Autowired
    private LoanApplicationDao loanApplicationDao;

    private ModelMapper modelMapper = new ModelMapper();

    @Override
    public LoanApplicationDto createLoanApplication(LoanApplicationDto dto) {
        LoanApplicationEntity entity = modelMapper.map(dto, LoanApplicationEntity.class);

        // Attach applicant (UserEntity)
        if (dto.getApplicantId() != null) {
            UserEntity user = new UserEntity();
            user.setUserId(dto.getApplicantId());
            entity.setApplicant(user);
        }

        entity.setCreatedAt(new Date());
        entity.setStatus(LoanApplicationEntity.LoanStatus.pending);

        loanApplicationDao.save(entity);

        return modelMapper.map(entity, LoanApplicationDto.class);
    }

    @Override
    public LoanApplicationDto getLoanApplicationById(Long id) {
        LoanApplicationEntity entity = loanApplicationDao.findById(id);
        return entity != null ? modelMapper.map(entity, LoanApplicationDto.class) : null;
    }

    @Override
    public List<LoanApplicationDto> getAllLoanApplications() {
        return loanApplicationDao.findAll().stream()
                .map(e -> modelMapper.map(e, LoanApplicationDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteLoanApplication(Long id) {
        loanApplicationDao.delete(id);
    }
}
