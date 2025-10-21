package com.jocata.loanmanagement.service;

import com.jocata.loanmanagement.dto.ApplicantDetailDto;
import java.util.List;

public interface ApplicantDetailService {
    ApplicantDetailDto saveApplicantDetail(ApplicantDetailDto applicantDetailDto);
    ApplicantDetailDto getApplicantDetailById(Long id);
    List<ApplicantDetailDto> getAllApplicantDetails();
    void deleteApplicantDetail(Long id);
}
