package com.jocata.loanmanagement.entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @Column(name = "user_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(name = "full_name", length = 100)
    private String fullName;

    @Column(name = "email", length = 100, unique = true)
    private String email;

    @Column(name = "mobile", length = 20)
    private String mobile;

    @Column(name = "password", length = 255)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt;

    @OneToMany(mappedBy = "applicant", cascade = CascadeType.ALL)
    private List<LoanApplicationEntity> loanApplications;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private ApplicantDetailEntity applicantDetail;

    public enum Role {
        APPLICANT, OFFICER, ADMIN
    }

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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public List<LoanApplicationEntity> getLoanApplications() {
        return loanApplications;
    }

    public void setLoanApplications(List<LoanApplicationEntity> loanApplications) {
        this.loanApplications = loanApplications;
    }

    public ApplicantDetailEntity getApplicantDetail() {
        return applicantDetail;
    }

    public void setApplicantDetail(ApplicantDetailEntity applicantDetail) {
        this.applicantDetail = applicantDetail;
    }
}
