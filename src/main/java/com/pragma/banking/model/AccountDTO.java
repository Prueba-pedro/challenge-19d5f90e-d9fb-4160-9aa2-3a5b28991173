package com.pragma.banking.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class AccountDTO {

    @Schema(description = "ID de la cuenta", example = "1")
    private Long id;
    @Schema(description = "Saldo de la cuenta", example = "1000.0")
    private Double balance;

    public AccountDTO() {
    }

    public AccountDTO(Long id, Double balance) {
        this.id = id;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}