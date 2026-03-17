package com.radix.loan_payment_system.loan.entity;

import com.radix.loan_payment_system.loan.model.LoanStatus;
import com.radix.loan_payment_system.payment.entity.Payment;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    private double loanAmount;

    private double remainingBalance;

    private int term;

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL)
    private List<Payment> payments = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    public Loan() {}

    public Loan(double loanAmount, int term) {
        this.loanAmount = loanAmount;
        this.remainingBalance = loanAmount;
        this.term = term;
        this.status = LoanStatus.ACTIVE;
    }

    public Long getLoanId() {
        return loanId;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }

    public int getTerm() {
        return term;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void setRemainingBalance(double remainingBalance) {
        this.remainingBalance = remainingBalance;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
    }
}
