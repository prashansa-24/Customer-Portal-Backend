package com.newgen.customerPortal.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.newgen.customerPortal.entity.LoanDetails;
import com.newgen.customerPortal.repository.LoanDetRepository;

@Service
public class LoanDetService {

    private final  LoanDetRepository loanDetRepo;

    public LoanDetService(LoanDetRepository loanDetRepo) {
        this.loanDetRepo = loanDetRepo;
    }

    public  List<LoanDetails> getLoanDetails(String customerId) {
        return loanDetRepo.findAllByCustomerId(customerId);
    }
}
