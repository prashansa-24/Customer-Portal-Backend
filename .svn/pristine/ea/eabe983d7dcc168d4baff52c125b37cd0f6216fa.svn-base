package com.newgen.customerPortal.service;

import org.springframework.stereotype.Service;

import com.newgen.customerPortal.dto.LoginDto;
import com.newgen.customerPortal.entity.CustomerLogin;
import com.newgen.customerPortal.repository.CustomerLoginRepository;

@Service
public class LoginService {
    private final CustomerLoginRepository customerLoginRepo;

    public LoginService(CustomerLoginRepository customerLoginRepo) {
        this.customerLoginRepo = customerLoginRepo;
    }
    
    public CustomerLogin login(LoginDto loginDto) {
        if(("id").equalsIgnoreCase(loginDto.getLoginMethod())){
            return customerLoginRepo.findByUserIdAndPassword(loginDto.getUserId(), loginDto.getPassword());
        } else if(("mobile").equalsIgnoreCase(loginDto.getLoginMethod())){
            return customerLoginRepo.findByMobileNo(loginDto.getMobileNumber());
        }
        return null;
    }
}
