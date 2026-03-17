package com.radix.loan_payment_system.loan.service;

import com.radix.loan_payment_system.loan.dto.CreateLoanRequest;
import com.radix.loan_payment_system.loan.dto.LoanResponse;
import com.radix.loan_payment_system.loan.entity.Loan;

public interface LoanService {

    LoanResponse createLoan(CreateLoanRequest request);

    LoanResponse getLoan(Long loanId);

}

