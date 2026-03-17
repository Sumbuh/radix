package com.radix.loan_payment_system.payment.controller;

import com.radix.loan_payment_system.loan.dto.LoanResponse;
import com.radix.loan_payment_system.payment.dto.PaymentRequest;
import com.radix.loan_payment_system.payment.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public LoanResponse makePayment(@RequestBody PaymentRequest request) {
        return paymentService.processPayment(request);
    }
}