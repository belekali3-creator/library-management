package com.example.library.controller;

import com.example.library.entity.Loan;
import com.example.library.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @PostMapping("/borrow/{bookId}")
    public Loan borrowBook(@PathVariable Long bookId, Authentication authentication) {
        return loanService.borrowBook(bookId, authentication.getName());
    }

    @PostMapping("/return/{loanId}")
    public Loan returnBook(@PathVariable Long loanId) {
        return loanService.returnBook(loanId);
    }

    @GetMapping("/my")
    public List<Loan> getMyLoans(Authentication authentication) {
        return loanService.getMyLoans(authentication.getName());
    }
}