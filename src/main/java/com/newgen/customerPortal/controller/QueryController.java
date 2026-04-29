package com.newgen.customerPortal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.newgen.customerPortal.entity.Queries;
import com.newgen.customerPortal.entity.ResponseData;
import com.newgen.customerPortal.service.QueryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1")
public class QueryController {
    private final QueryService queryService;

    public QueryController(QueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping("/queries/{customerId}")
    private ResponseData<?> getAllQueries(@PathVariable String customerId) {
        return new ResponseData<>(200, "All queries fetched successfully", queryService.getAllQueries(customerId));
    }

    @PostMapping("/query")
    public ResponseData<?> addQuery(@RequestBody Queries entity) {
        return new ResponseData<>(201, "Query added successfully", queryService.addQuery(entity));
    }

}
