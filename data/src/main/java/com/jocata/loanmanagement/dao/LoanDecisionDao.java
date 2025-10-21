package com.jocata.loanmanagement.dao;

import com.jocata.loanmanagement.entity.LoanDecisionEntity;
import java.util.List;

public interface LoanDecisionDao {
    void save(LoanDecisionEntity decision);
    LoanDecisionEntity findById(Long id);
    List<LoanDecisionEntity> findAll();
    void delete(Long id);
}
