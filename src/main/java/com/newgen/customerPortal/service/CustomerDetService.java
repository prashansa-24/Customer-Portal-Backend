package com.newgen.customerPortal.service;

import org.springframework.stereotype.Service;

import com.newgen.customerPortal.entity.CustomerDetails;
import com.newgen.customerPortal.repository.CustomerDetRepository;

@Service
public class CustomerDetService {

    private final CustomerDetRepository customerDetRepo;

    public CustomerDetService(CustomerDetRepository customerDetRepo) {
        this.customerDetRepo = customerDetRepo;
    }

    public CustomerDetails getCustomerDetails(String customerId) {
        return customerDetRepo.findByCustomerId(customerId);
    }
    
    
}
