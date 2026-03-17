package com.radix.loan_payment_system.payment.repository;

import com.radix.loan_payment_system.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
