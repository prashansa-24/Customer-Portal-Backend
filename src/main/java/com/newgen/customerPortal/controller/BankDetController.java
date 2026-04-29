package com.newgen.customerPortal.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.newgen.customerPortal.entity.BankDetails;
import com.newgen.customerPortal.entity.ResponseData;
import com.newgen.customerPortal.service.BankDetService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/bankDetails")
public class BankDetController {

    private final BankDetService bankDetService;

    public BankDetController(BankDetService bankDetService) {
        this.bankDetService = bankDetService;
    }

    @GetMapping("/{customerId}")
    public ResponseData<?> getBankDetails(@PathVariable String customerId) {
        return new ResponseData<>(200, "Bank Details Fetched Successfully", bankDetService.getBankDetails(customerId));
    }

    @PostMapping
    public ResponseData<?> addBankAccount(@RequestBody BankDetails bankDetails) {
        return new ResponseData<>(201, "Bank account added successfully", bankDetService.addBankAccount(bankDetails));
    }

    @PutMapping("/{accountId}")
    public ResponseData<?> updateBankAccount(@PathVariable String accountId,@RequestBody BankDetails bankDetails) {
        BankDetails updated = bankDetService.updateBankAccount(accountId, bankDetails);
        if (updated == null) {
            return new ResponseData<>(404, "Bank account not found");
        }
        return new ResponseData<>(200, "Bank account updated successfully", updated);
    }


    @PutMapping("/{accountId}/primary")
    public ResponseData<?> setPrimary(@PathVariable String accountId) {
        BankDetails updated = bankDetService.setPrimary(accountId);
        if (updated == null) {
            return new ResponseData<>(404, "Bank account not found");
        }
        return new ResponseData<>(200, "Primary account updated successfully", updated);
    }

}
