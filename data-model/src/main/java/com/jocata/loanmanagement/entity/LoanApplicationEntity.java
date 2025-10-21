package com.jocata.loanmanagement.entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "loan_applications")
public class LoanApplicationEntity {

    @Id
    @Column(name = "loan_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    @ManyToOne
    @JoinColumn(name = "applicant_id")
    private UserEntity applicant;

    @Column(name = "loan_type", length = 50)
    private String loanType;

    @Column(name = "amount")
    private Double amount;

    @Column(name = "tenure_months")
    private Integer tenureMonths;

    @Column(name = "interest_rate")
    private Double interestRate;

    @Column(name = "credit_score")
    private Integer creditScore;

    @Enumerated(EnumType.STRING)
    @Column(name = "credit_rating")
    private CreditRating creditRating;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private LoanStatus status;

    @Column(name = "decision_reason", length = 255)
    private String decisionReason;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private List<LoanDocumentEntity> documents;

    @OneToMany(mappedBy = "loanApplication", cascade = CascadeType.ALL)
    private List<LoanDecisionEntity> decisions;

    public enum CreditRating {
        excellent, good, fair, poor, bad
    }

    public enum LoanStatus {
        pending, approved, rejected
    }

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public UserEntity getApplicant() {
        return applicant;
    }

    public void setApplicant(UserEntity applicant) {
        this.applicant = applicant;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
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

    public Integer getTenureMonths() {
        return tenureMonths;
    }

    public void setTenureMonths(Integer tenureMonths) {
        this.tenureMonths = tenureMonths;
    }

    public Integer getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(Integer creditScore) {
        this.creditScore = creditScore;
    }

    public CreditRating getCreditRating() {
        return creditRating;
    }

    public void setCreditRating(CreditRating creditRating) {
        this.creditRating = creditRating;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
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

    public List<LoanDocumentEntity> getDocuments() {
        return documents;
    }

    public void setDocuments(List<LoanDocumentEntity> documents) {
        this.documents = documents;
    }

    public List<LoanDecisionEntity> getDecisions() {
        return decisions;
    }

    public void setDecisions(List<LoanDecisionEntity> decisions) {
        this.decisions = decisions;
    }
}
