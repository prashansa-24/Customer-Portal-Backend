package com.newgen.customerPortal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.newgen.customerPortal.entity.LoanDetails;

public interface LoanDetRepository extends JpaRepository<LoanDetails, String> {

    List<LoanDetails> findAllByCustomerId(String customerId);

}
