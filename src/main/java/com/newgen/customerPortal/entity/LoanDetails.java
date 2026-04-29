package com.newgen.customerPortal.entity;

import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "LMSCP_Loan_Details")
public class LoanDetails {
    
    @Id
    @Column(name = "Loan_ID")
    private String loanId;

    @Column(name = "Customer_ID", nullable = false)
    private String customerId;

    @Column(name = "Loan_Type")
    private String loanType;

    @Column(name = "Currency")
    private String currency;

    @Column(name = "Loan_Amount")
    private String loanAmount;

    @Column(name = "Outstanding")
    private String outstanding;

    @Column(name = "Interest_Rate")
    private String interestRate;

    @Column(name = "EMI")
    private String emi;

    @Column(name = "Next_Due_Date")
    private LocalDate nextDueDate;

    @Column(name = "Status")
    private String status;

    @Column(name = "Photo")
    private String photo;

    public String getLoanId() {
        return loanId;
    }

    public void setLoanId(String loanId) {
        this.loanId = loanId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(String loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getOutstanding() {
        return outstanding;
    }

    public void setOutstanding(String outstanding) {
        this.outstanding = outstanding;
    }

    public String getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(String interestRate) {
        this.interestRate = interestRate;
    }

    public String getEmi() {
        return emi;
    }

    public void setEmi(String emi) {
        this.emi = emi;
    }

    public LocalDate getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(LocalDate nextDueDate) {
        this.nextDueDate = nextDueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    
}
