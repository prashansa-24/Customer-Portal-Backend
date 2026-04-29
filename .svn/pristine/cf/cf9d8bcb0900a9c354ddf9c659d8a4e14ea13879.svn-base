package com.newgen.customerPortal.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.newgen.customerPortal.entity.ResponseData;
import com.newgen.customerPortal.service.LoanDetService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/v1")
public class LoanDetController {

    private final LoanDetService loanDetService;

    public LoanDetController(LoanDetService loanDetService) {
        this.loanDetService = loanDetService;
    }

    @GetMapping("/loanDetails/{customerId}")
    public ResponseData<?> getLoanDetails(@PathVariable String customerId) {
        return new ResponseData<>(200, "Loan details fetched successfully", loanDetService.getLoanDetails(customerId));
    }

}
