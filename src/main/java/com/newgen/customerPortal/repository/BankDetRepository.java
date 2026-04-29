package com.newgen.customerPortal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.newgen.customerPortal.entity.BankDetails;

public interface BankDetRepository extends JpaRepository<BankDetails, String> {

    List<BankDetails> findByCustomerId(String customerId);

    BankDetails deleteByAccountId(String accountId);

    @Modifying
    @Query("UPDATE BankDetails b SET b.primary = 'No' WHERE b.customerId = :customerId AND b.primary = 'Yes'")
    void clearPrimaryForCustomer(String customerId);

}
