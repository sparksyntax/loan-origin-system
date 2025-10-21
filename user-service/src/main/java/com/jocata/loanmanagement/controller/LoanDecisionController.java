package com.jocata.loanmanagement.controller;

import com.jocata.loanmanagement.dto.LoanDecisionDto;
import com.jocata.loanmanagement.service.LoanDecisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loan-decisions")
public class LoanDecisionController {

    @Autowired
    private LoanDecisionService loanDecisionService;

    @PostMapping("/makeDecision")
    public LoanDecisionDto makeDecision(@RequestBody LoanDecisionDto dto) {
        return loanDecisionService.makeDecision(dto);
    }
}
