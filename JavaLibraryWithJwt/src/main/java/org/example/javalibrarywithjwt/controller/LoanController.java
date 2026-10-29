package org.example.javalibrarywithjwt.controller;

import org.example.javalibrarywithjwt.repository.LoanRepository;
import org.example.javalibrarywithjwt.service.LoanService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }
}
