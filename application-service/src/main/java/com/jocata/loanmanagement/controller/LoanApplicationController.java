package com.jocata.loanmanagement.controller;

import com.jocata.loanmanagement.request.LoanApplicationRequest;
import com.jocata.loanmanagement.dto.UserDto;
import com.jocata.loanmanagement.service.LoanApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
public class LoanApplicationController {

    @Autowired
    private LoanApplicationService loanApplicationService;

    @PostMapping("/createloanapp")
    public UserDto createLoanApplication(@RequestBody LoanApplicationRequest loanApplicationRequest) {
        if ((!loanApplicationRequest.getAadhaarNumber().isBlank()
                || !loanApplicationRequest.getPanNumber().isBlank()) && !loanApplicationRequest.getMobileNumber().isBlank()) {
            return loanApplicationService.createLoanApplication(loanApplicationRequest);
        }
        else {
            return null;
        }
    }
}
