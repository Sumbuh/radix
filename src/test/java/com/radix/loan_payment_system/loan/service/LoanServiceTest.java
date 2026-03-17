package com.radix.loan_payment_system.loan.service;

import com.radix.loan_payment_system.loan.dto.CreateLoanRequest;
import com.radix.loan_payment_system.loan.dto.LoanResponse;
import com.radix.loan_payment_system.loan.entity.Loan;
import com.radix.loan_payment_system.loan.repository.LoanRepository;
import com.radix.loan_payment_system.exception.LoanNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {

    @Mock
    private LoanRepository loanRepository;

    @InjectMocks
    private LoanServiceImpl loanService;

    @Test
    void shouldCreateLoanSuccessfully() {

        CreateLoanRequest request = new CreateLoanRequest();
        // simulate input
        request = new CreateLoanRequest() {
            public Double getLoanAmount() { return 10000.0; }
            public int getTerm() { return 12; }
        };

        Loan savedLoan = new Loan(10000, 12);

        when(loanRepository.save(any(Loan.class))).thenReturn(savedLoan);

        LoanResponse response = loanService.createLoan(request);

        assertEquals(10000, response.getLoanAmount());
        assertEquals(10000, response.getRemainingBalance());
        assertEquals(12, response.getTerm());
    }

    @Test
    void shouldGetLoanSuccessfully() {

        Loan loan = new Loan(10000, 12);

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        LoanResponse response = loanService.getLoan(1L);

        assertEquals(10000, response.getLoanAmount());
    }

    @Test
    void shouldThrowExceptionWhenLoanNotFound() {

        when(loanRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(LoanNotFoundException.class,
                () -> loanService.getLoan(1L));
    }
}