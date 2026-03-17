package com.radix.loan_payment_system.payment.entity;

import com.radix.loan_payment_system.loan.entity.Loan;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;

    private double paymentAmount;

    private LocalDateTime paymentDate;

    public Payment() {}

    public Payment(Loan loan, double paymentAmount) {
        this.loan = loan;
        this.paymentAmount = paymentAmount;
        this.paymentDate = LocalDateTime.now();
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public Loan getLoan() {
        return loan;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }
}