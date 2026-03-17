package com.radix.loan_payment_system.loan.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CreateLoanRequest {

    @NotNull
    @DecimalMin(value = "0.01", message = "Loan amount must be greater than 0")
    private Double loanAmount;
    @NotNull
    @Min(value = 1, message = "Term must be at least 1 month")
    private int term;

    public Double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public int getTerm() {
        return term;
    }

    public void setTerm(int term) {
        this.term = term;
    }

    @Override
    public String toString() {
        return "CreateLoanRequest{" +
                "loanAmount=" + loanAmount +
                ", term=" + term +
                '}';
    }
}
