package com.jocata.loanmanagement.dto;

import java.util.Date;
import java.util.List;

public class LoanApplicationDto {
    private Long loanId;
    private Long applicantId;
    private String loanType;
    private Double amount;
    private Integer tenureMonths;
    private Double interestRate;
    private Integer creditScore;
    private String creditRating; // excellent, good, fair, poor, bad
    private String status;       // pending, approved, rejected
    private String decisionReason;
    private Date createdAt;

    private List<LoanDocumentDto> documents;
    private List<LoanDecisionDto> decisions;

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public Long getApplicantId() {
        return applicantId;
    }

    public void setApplicantId(Long applicantId) {
        this.applicantId = applicantId;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public Integer getTenureMonths() {
        return tenureMonths;
    }

    public void setTenureMonths(Integer tenureMonths) {
        this.tenureMonths = tenureMonths;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public Integer getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(Integer creditScore) {
        this.creditScore = creditScore;
    }

    public String getCreditRating() {
        return creditRating;
    }

    public void setCreditRating(String creditRating) {
        this.creditRating = creditRating;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDecisionReason() {
        return decisionReason;
    }

    public void setDecisionReason(String decisionReason) {
        this.decisionReason = decisionReason;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public List<LoanDocumentDto> getDocuments() {
        return documents;
    }

    public void setDocuments(List<LoanDocumentDto> documents) {
        this.documents = documents;
    }

    public List<LoanDecisionDto> getDecisions() {
        return decisions;
    }

    public void setDecisions(List<LoanDecisionDto> decisions) {
        this.decisions = decisions;
    }
}
