package com.jocata.loanmanagement.service;

import com.jocata.loanmanagement.dto.LoanApplicationDto;

import java.util.List;

public interface LoanApplicationService {
    LoanApplicationDto createLoanApplication(LoanApplicationDto dto);
    LoanApplicationDto getLoanApplicationById(Long id);
    List<LoanApplicationDto> getAllLoanApplications();
    void deleteLoanApplication(Long id);
}
