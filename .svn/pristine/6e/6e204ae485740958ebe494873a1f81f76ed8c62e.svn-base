package com.newgen.customerPortal.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.newgen.customerPortal.entity.ResponseData;
import com.newgen.customerPortal.service.CustomerDetService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api/v1")
public class CustomerDetController {

    private final CustomerDetService customerDetService;

    public CustomerDetController(CustomerDetService customerDetService) {
        this.customerDetService = customerDetService;
    }

    @GetMapping("/profile/{customerId}")
    public ResponseData<?> getCustomerProfile(@PathVariable String customerId) {
        return new ResponseData<>(200, "Customer details fetched successfully",
         customerDetService.getCustomerDetails(customerId));
    }
    
    
}
