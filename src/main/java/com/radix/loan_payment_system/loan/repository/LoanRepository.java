package com.radix.loan_payment_system.loan.repository;

import com.radix.loan_payment_system.loan.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {
}
