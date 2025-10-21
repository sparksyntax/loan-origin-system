package com.jocata.loanmanagement.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "loan_decisions")
public class LoanDecisionEntity {

    @Id
    @Column(name = "decision_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long decisionId;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private LoanApplicationEntity loanApplication;

    @ManyToOne
    @JoinColumn(name = "decided_by")
    private UserEntity decidedBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "decision")
    private Decision decision;

    @Column(name = "remarks", length = 255)
    private String remarks;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "decision_date")
    private Date decisionDate;

    public enum Decision {
        approved, rejected
    }

    public Long getDecisionId() {
        return decisionId;
    }

    public void setDecisionId(Long decisionId) {
        this.decisionId = decisionId;
    }

    public LoanApplicationEntity getLoanApplication() {
        return loanApplication;
    }

    public void setLoanApplication(LoanApplicationEntity loanApplication) {
        this.loanApplication = loanApplication;
    }

    public Decision getDecision() {
        return decision;
    }

    public void setDecision(Decision decision) {
        this.decision = decision;
    }

    public UserEntity getDecidedBy() {
        return decidedBy;
    }

    public void setDecidedBy(UserEntity decidedBy) {
        this.decidedBy = decidedBy;
    }

    public Date getDecisionDate() {
        return decisionDate;
    }

    public void setDecisionDate(Date decisionDate) {
        this.decisionDate = decisionDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
