package com.radix.loan_payment_system.loan.controller;

import com.radix.loan_payment_system.loan.dto.CreateLoanRequest;
import com.radix.loan_payment_system.loan.dto.LoanResponse;
import com.radix.loan_payment_system.loan.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public LoanResponse createLoan(@Valid @RequestBody CreateLoanRequest request) {
        return loanService.createLoan(request);
    }

    @GetMapping("/{loanId}")
    public LoanResponse getLoan(@Valid @PathVariable Long loanId) {
        return loanService.getLoan(loanId);
    }
}
