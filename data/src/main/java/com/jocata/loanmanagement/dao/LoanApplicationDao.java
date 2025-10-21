package com.jocata.loanmanagement.dao;

import com.jocata.loanmanagement.entity.LoanApplicationEntity;

import java.util.List;

public interface LoanApplicationDao {
    void save(LoanApplicationEntity loanApplication);
    LoanApplicationEntity findById(Long id);
    List<LoanApplicationEntity> findAll();
    void delete(Long id);
}
