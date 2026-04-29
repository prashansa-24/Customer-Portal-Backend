package com.newgen.customerPortal.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.newgen.customerPortal.entity.PaymentSchedule;
import com.newgen.customerPortal.repository.PaymentScheduleRepository;

@Service
public class PaymentScheduleService {

    private final PaymentScheduleRepository paymentScheduleRepo;

        public PaymentScheduleService(PaymentScheduleRepository paymentScheduleRepo) {
            this.paymentScheduleRepo = paymentScheduleRepo;
        }   

    public List <PaymentSchedule> getPaymentSchedule(String loanId) {
        return paymentScheduleRepo.findByLoanId(loanId);
    }
    
}
