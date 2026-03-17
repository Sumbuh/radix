package com.radix.loan_payment_system.loan.dto;

import com.radix.loan_payment_system.loan.model.LoanStatus;

public class LoanResponse {

    private Long loanId;
    private double loanAmount;
    private double remainingBalance;
    private int term;
    private LoanStatus status;

    public LoanResponse(Long loanId, double loanAmount, double remainingBalance, int term, LoanStatus status) {
        this.loanId = loanId;
        this.loanAmount = loanAmount;
        this.remainingBalance = remainingBalance;
        this.term = term;
        this.status = status;
    }

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }

    public void setRemainingBalance(double remainingBalance) {
        this.remainingBalance = remainingBalance;
    }

    public int getTerm() {
        return term;
    }

    public void setTerm(int term) {
        this.term = term;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
    }
}
