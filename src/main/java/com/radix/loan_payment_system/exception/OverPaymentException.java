package com.radix.loan_payment_system.exception;

public class OverPaymentException extends RuntimeException {

    public OverPaymentException(String message) {
        super(message);
    }
}
