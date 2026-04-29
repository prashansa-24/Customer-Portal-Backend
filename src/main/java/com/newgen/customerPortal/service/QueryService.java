package com.newgen.customerPortal.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.newgen.customerPortal.entity.Queries;
import com.newgen.customerPortal.repository.QueryRepository;

@Service
public class QueryService {
    
    public final QueryRepository queryRepo;

    public QueryService(QueryRepository queryRepo) {
        this.queryRepo = queryRepo;
    }

    public List<Queries> getAllQueries(String customerId) {
        return queryRepo.findByCustomerId(customerId);
    }
    
    public Queries addQuery(Queries query) {
        return queryRepo.save(query);
    }
}
