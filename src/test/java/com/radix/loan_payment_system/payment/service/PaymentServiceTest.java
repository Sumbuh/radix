package com.radix.loan_payment_system.payment.service;

import com.radix.loan_payment_system.loan.entity.Loan;
import com.radix.loan_payment_system.loan.model.LoanStatus;
import com.radix.loan_payment_system.loan.repository.LoanRepository;
import com.radix.loan_payment_system.payment.dto.PaymentRequest;
import com.radix.loan_payment_system.payment.entity.Payment;
import com.radix.loan_payment_system.payment.repository.PaymentRepository;
import com.radix.loan_payment_system.exception.OverPaymentException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private LoanRepository loanRepository;

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    @Test
    void shouldProcessPaymentSuccessfully() {

        Loan loan = new Loan(10000, 12);

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        PaymentRequest request = new PaymentRequest() {
            public Long getLoanId() { return 1L; }
            public double getPaymentAmount() { return 2000; }
        };

        paymentService.processPayment(request);

        assertEquals(8000, loan.getRemainingBalance());

        verify(paymentRepository, times(1)).save(any(Payment.class));
    }

    @Test
    void shouldThrowExceptionOnOverPayment() {

        Loan loan = new Loan(10000, 12);

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        PaymentRequest request = new PaymentRequest() {
            public Long getLoanId() { return 1L; }
            public double getPaymentAmount() { return 15000; }
        };

        assertThrows(OverPaymentException.class,
                () -> paymentService.processPayment(request));
    }

    @Test
    void shouldSetLoanToSettledWhenFullyPaid() {

        Loan loan = new Loan(10000, 12);

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        PaymentRequest request = new PaymentRequest() {
            public Long getLoanId() { return 1L; }
            public double getPaymentAmount() { return 10000; }
        };

        paymentService.processPayment(request);

        assertEquals(0, loan.getRemainingBalance());
        assertEquals(LoanStatus.SETTLED, loan.getStatus());
    }
}
