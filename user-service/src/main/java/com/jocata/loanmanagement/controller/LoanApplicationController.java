package com.jocata.loanmanagement.controller;

import com.jocata.loanmanagement.dto.LoanApplicationDto;
import com.jocata.loanmanagement.service.LoanApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanApplicationController {

    @Autowired
    private LoanApplicationService loanApplicationService;

    @PostMapping("/create")
    public LoanApplicationDto createLoan(@RequestBody LoanApplicationDto dto) {
        return loanApplicationService.createLoanApplication(dto);
    }

    @GetMapping("/{id}")
    public LoanApplicationDto getLoan(@PathVariable Long id) {
        return loanApplicationService.getLoanApplicationById(id);
    }

    @GetMapping
    public List<LoanApplicationDto> getAllLoans() {
        return loanApplicationService.getAllLoanApplications();
    }

    @DeleteMapping("/{id}")
    public void deleteLoan(@PathVariable Long id) {
        loanApplicationService.deleteLoanApplication(id);
    }
}
