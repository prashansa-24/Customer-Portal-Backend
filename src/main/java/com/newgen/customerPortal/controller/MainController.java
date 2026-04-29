package com.newgen.customerPortal.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class MainController {
    @GetMapping("/test")
    public String test() {
        return new String("Success");
    }

}
