package com.newgen.customerPortal.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.newgen.customerPortal.entity.ResponseData;
import com.newgen.customerPortal.service.PaymentScheduleService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("api/v1")
public class PaymentScheduleControlller {

    private final PaymentScheduleService paymentScheduleService;

    public PaymentScheduleControlller(PaymentScheduleService paymentScheduleService) {
        this.paymentScheduleService = paymentScheduleService;
    }


    @GetMapping("/paymentSchedule/{loanId}")
    public ResponseData<?> getPaymentSchedule(@PathVariable String loanId) {
        return new ResponseData<>(200,"Payment Schedule Fetched Successfully", paymentScheduleService.getPaymentSchedule(loanId));
    }
    

}
