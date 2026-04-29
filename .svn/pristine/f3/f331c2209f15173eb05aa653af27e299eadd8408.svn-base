package com.newgen.customerPortal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.newgen.customerPortal.entity.PaymentSchedule;

public interface PaymentScheduleRepository extends JpaRepository<PaymentSchedule, Long> {
    
   List<PaymentSchedule> findByLoanId(String loanId);
    
}
