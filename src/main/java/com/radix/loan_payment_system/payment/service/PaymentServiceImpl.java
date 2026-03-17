package com.radix.loan_payment_system.payment.service;

import com.radix.loan_payment_system.loan.dto.LoanResponse;
import com.radix.loan_payment_system.loan.entity.Loan;
import com.radix.loan_payment_system.loan.model.LoanStatus;
import com.radix.loan_payment_system.loan.repository.LoanRepository;
import com.radix.loan_payment_system.payment.dto.PaymentRequest;
import com.radix.loan_payment_system.payment.entity.Payment;
import com.radix.loan_payment_system.payment.repository.PaymentRepository;
import com.radix.loan_payment_system.exception.LoanNotFoundException;
import com.radix.loan_payment_system.exception.OverPaymentException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final LoanRepository loanRepository;
    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(LoanRepository loanRepository, PaymentRepository paymentRepository) {
        this.loanRepository = loanRepository;
        this.paymentRepository = paymentRepository;
    }

    @Override
    @Transactional
    public LoanResponse processPayment(PaymentRequest request) {

        Loan loan = loanRepository.findById(request.getLoanId())
                .orElseThrow(() -> new LoanNotFoundException("Loan not found"));

        if (request.getPaymentAmount() > loan.getRemainingBalance()) {
            throw new OverPaymentException("Payment exceeds remaining balance");
        }

        loan.setRemainingBalance(loan.getRemainingBalance() - request.getPaymentAmount());

        if (loan.getRemainingBalance() == 0) {
            loan.setStatus(LoanStatus.SETTLED);
        }

        loanRepository.save(loan);
        //save payment
        Payment payment = new Payment(
                loan,
                request.getPaymentAmount()
        );
        paymentRepository.save(payment);

        // Return updated loan
        return new LoanResponse(
                loan.getLoanId(),
                loan.getLoanAmount(),
                loan.getRemainingBalance(),
                loan.getTerm(),
                loan.getStatus()
        );

    }
}
