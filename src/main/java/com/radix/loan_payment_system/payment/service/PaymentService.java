package com.radix.loan_payment_system.payment.service;

import com.radix.loan_payment_system.loan.dto.LoanResponse;
import com.radix.loan_payment_system.payment.dto.PaymentRequest;

public interface PaymentService {

    LoanResponse processPayment(PaymentRequest request);
}
