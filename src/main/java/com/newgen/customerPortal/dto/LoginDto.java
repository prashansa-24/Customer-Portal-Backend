package com.newgen.customerPortal.dto;

public class LoginDto {

    private String userId;
    private String password;
    private String mobileNumber;
    private String loginMethod;

    public LoginDto() {
    }

    public LoginDto(String userId, String password, String mobileNumber, String loginMethod) {
        this.userId = userId;
        this.password = password;
        this.mobileNumber = mobileNumber;
        this.loginMethod = loginMethod;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getLoginMethod() {
        return loginMethod;
    }

    public void setLoginMethod(String loginMethod) {
        this.loginMethod = loginMethod;
    }

}
