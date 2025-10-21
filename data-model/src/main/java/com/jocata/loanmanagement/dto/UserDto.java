package com.jocata.loanmanagement.dto;

import java.util.Date;
import java.util.List;

public class UserDto {
    private Long userId;
    private String fullName;
    private String email;
    private String mobile;
    private String password;
    private String role;   // applicant, officer, admin
    private Date createdAt;

    private List<LoanApplicationDto> loanApplications;
    private ApplicantDetailDto applicantDetail;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public ApplicantDetailDto getApplicantDetail() {
        return applicantDetail;
    }

    public void setApplicantDetail(ApplicantDetailDto applicantDetail) {
        this.applicantDetail = applicantDetail;
    }

    public List<LoanApplicationDto> getLoanApplications() {
        return loanApplications;
    }

    public void setLoanApplications(List<LoanApplicationDto> loanApplications) {
        this.loanApplications = loanApplications;
    }
}
