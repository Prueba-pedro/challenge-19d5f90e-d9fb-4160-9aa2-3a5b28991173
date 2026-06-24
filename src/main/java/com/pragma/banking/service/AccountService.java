package com.pragma.banking.service;

import com.pragma.banking.model.AccountDTO;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountService {

    public AccountDTO getAccountBalance(Long id) {
        // Simular consulta a backend
        return new AccountDTO(id, 1000.0);
    }

    public List<AccountDTO> getTransactions() {
        // Simular consulta a backend
        return List.of(new AccountDTO(1L, 1000.0), new AccountDTO(2L, 2000.0));
    }
}