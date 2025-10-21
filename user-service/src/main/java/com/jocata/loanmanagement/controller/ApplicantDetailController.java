package com.jocata.loanmanagement.controller;

import com.jocata.loanmanagement.dto.ApplicantDetailDto;
import com.jocata.loanmanagement.service.ApplicantDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applicants")
public class ApplicantDetailController {

    @Autowired
    private ApplicantDetailService applicantDetailService;

    @PostMapping("/create")
    public ApplicantDetailDto createApplicant(@RequestBody ApplicantDetailDto applicantDetailDto) {
        return applicantDetailService.saveApplicantDetail(applicantDetailDto);
    }

    @GetMapping("/{id}")
    public ApplicantDetailDto getApplicant(@PathVariable Long id) {
        return applicantDetailService.getApplicantDetailById(id);
    }

    @GetMapping("/getAllApplicants")
    public List<ApplicantDetailDto> getAllApplicants() {
        return applicantDetailService.getAllApplicantDetails();
    }

    @DeleteMapping("/{id}")
    public void deleteApplicant(@PathVariable Long id) {
        applicantDetailService.deleteApplicantDetail(id);
    }
}
