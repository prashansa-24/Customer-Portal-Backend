package com.newgen.customerPortal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.newgen.customerPortal.entity.CustomerLogin;

public interface CustomerLoginRepository extends JpaRepository<CustomerLogin, Long> {
    CustomerLogin findByUserIdAndPassword(String userId, String password);
    CustomerLogin findByMobileNo(String mobileNo);
}
