package com.newgen.customerPortal.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.newgen.customerPortal.dto.LoginDto;
import com.newgen.customerPortal.entity.ResponseData;
import com.newgen.customerPortal.service.LoginService;

@RestController
@RequestMapping("api/v1")
public class LoginController {
    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    private ResponseData<?> Logincontroller(@RequestBody LoginDto loginDto) {
        return new ResponseData<>(200, "Login Successfull", loginService.login(loginDto));
    }

}
