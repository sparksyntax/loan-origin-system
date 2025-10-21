package com.jocata.loanmanagement.service;

import com.jocata.loanmanagement.request.LoanApplicationRequest;
import com.jocata.loanmanagement.dto.UserDto;

public interface LoanApplicationService {

    public UserDto createLoanApplication(LoanApplicationRequest loanApplicationRequest);
}
