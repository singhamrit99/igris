package com.igris.portfolio.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.igris.portfolio.constants.AccountStatus;

public class AccountDTO {

    private Integer accountId;
    private Integer userId;
    private String accountName;
    private LocalDateTime creationDate;
    private AccountStatus status;
    private BigDecimal currentBalance;
    private String currency;
    private String description;

    public AccountDTO() {}

    public AccountDTO(Integer accountId, Integer userId, String accountName,
                      LocalDateTime creationDate, AccountStatus status,
                      BigDecimal currentBalance, String currency, String description) {
        this.accountId = accountId;
        this.userId = userId;
        this.accountName = accountName;
        this.creationDate = creationDate;
        this.status = status;
        this.currentBalance = currentBalance;
        this.currency = currency;
        this.description = description;
    }

    public Integer getAccountId() {
        return accountId;
    }

    public void setAccountId(Integer accountId) {
        this.accountId = accountId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public BigDecimal getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(BigDecimal currentBalance) {
        this.currentBalance = currentBalance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
