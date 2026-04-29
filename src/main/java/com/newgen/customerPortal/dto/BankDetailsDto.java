package com.newgen.customerPortal.dto;

public class BankDetailsDto {

    private String accountId;
    private String customerId;
    private String bankName;
    private String accountNo;
    private String ifsc;
    private String type;
    private Boolean primary;
    private Boolean autoDebit;

    public BankDetailsDto() {}

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getIfsc() {
        return ifsc;
    }

    public void setIfsc(String ifsc) {
        this.ifsc = ifsc;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Boolean getPrimary() {
        return primary;
    }

    public void setPrimary(Boolean primary) {
        this.primary = primary;
    }

    public Boolean getAutoDebit() {
        return autoDebit;
    }

    public void setAutoDebit(Boolean autoDebit) {
        this.autoDebit = autoDebit;
    }
}
