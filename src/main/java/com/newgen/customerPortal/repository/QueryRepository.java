package com.newgen.customerPortal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.newgen.customerPortal.entity.Queries;

public interface QueryRepository extends JpaRepository<Queries, String> {
    List<Queries> findByCustomerId(String customerId);
}
