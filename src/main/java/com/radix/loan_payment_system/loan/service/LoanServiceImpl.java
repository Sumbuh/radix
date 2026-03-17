package com.radix.loan_payment_system.loan.service;

import com.radix.loan_payment_system.loan.dto.CreateLoanRequest;
import com.radix.loan_payment_system.loan.dto.LoanResponse;
import com.radix.loan_payment_system.loan.entity.Loan;
import com.radix.loan_payment_system.loan.repository.LoanRepository;
import com.radix.loan_payment_system.exception.LoanNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;

    public LoanServiceImpl(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    public LoanResponse createLoan(CreateLoanRequest request) {

        Loan loan = new Loan(request.getLoanAmount(), request.getTerm());

        Loan savedLoan = loanRepository.save(loan);

        return new LoanResponse(
                savedLoan.getLoanId(),
                savedLoan.getLoanAmount(),
                savedLoan.getRemainingBalance(),
                savedLoan.getTerm(),
                savedLoan.getStatus()
        );
    }

    @Override
    public LoanResponse getLoan(Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException("Loan not found"));

        return new LoanResponse(
                loan.getLoanId(),
                loan.getLoanAmount(),
                loan.getRemainingBalance(),
                loan.getTerm(),
                loan.getStatus()
        );
    }
}