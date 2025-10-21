package com.jocata.loanmanagement.serviceimpl;

import com.jocata.loanmanagement.dao.LoanApplicationDao;
import com.jocata.loanmanagement.dao.LoanDecisionDao;
import com.jocata.loanmanagement.dto.LoanDecisionDto;
import com.jocata.loanmanagement.entity.LoanDecisionEntity;
import com.jocata.loanmanagement.entity.LoanApplicationEntity;
import com.jocata.loanmanagement.entity.UserEntity;
import com.jocata.loanmanagement.service.LoanDecisionService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;

@Service
public class LoanDecisionServiceImpl implements LoanDecisionService {

    private final ModelMapper modelMapper = new ModelMapper();

    @Autowired
    private LoanDecisionDao loanDecisionDao;

    @Autowired
    private LoanApplicationDao loanApplicationDao;

    @Override
    public LoanDecisionDto makeDecision(LoanDecisionDto decisionDto) {

        LoanDecisionEntity entity = new LoanDecisionEntity();

        entity.setDecisionDate(new Date());
        entity.setRemarks(decisionDto.getRemarks());

        entity.setDecision(LoanDecisionEntity.Decision.valueOf(decisionDto.getDecision()));

        LoanApplicationEntity loan = new LoanApplicationEntity();
        loan.setLoanId(decisionDto.getLoanId());
        entity.setLoanApplication(loan);

        UserEntity user = new UserEntity();
        user.setUserId(decisionDto.getDecidedBy());
        entity.setDecidedBy(user);

        loanDecisionDao.save(entity);

        if (decisionDto.getDecision().equalsIgnoreCase("approved")) {
            loan.setStatus(LoanApplicationEntity.LoanStatus.approved);
        } else if (decisionDto.getDecision().equalsIgnoreCase("rejected")) {
            loan.setStatus(LoanApplicationEntity.LoanStatus.rejected);
        }
        loanApplicationDao.save(loan);

        return modelMapper.map(entity, LoanDecisionDto.class);
    }
}
