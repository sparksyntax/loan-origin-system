package com.jocata.loanmanagement.service;

import com.jocata.loanmanagement.dto.LoanDecisionDto;

public interface LoanDecisionService {
    LoanDecisionDto makeDecision(LoanDecisionDto decisionDto);
}
