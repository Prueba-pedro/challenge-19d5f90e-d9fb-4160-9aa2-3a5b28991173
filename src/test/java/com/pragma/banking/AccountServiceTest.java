package com.pragma.banking;

import com.pragma.banking.model.AccountDTO;
import com.pragma.banking.service.AccountService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class AccountServiceTest {

    @Test
    public void getAccountBalance() {
        AccountService accountService = new AccountService();
        AccountDTO accountDTO = accountService.getAccountBalance(1L);
        assertNotNull(accountDTO);
        assertEquals(1L, accountDTO.getId());
        assertEquals(1000.0, accountDTO.getBalance());
    }

    @Test
    public void getTransactions() {
        AccountService accountService = new AccountService();
        List<AccountDTO> transactions = accountService.getTransactions();
        assertNotNull(transactions);
        assertEquals(2, transactions.size());
        assertEquals(1L, transactions.get(0).getId());
        assertEquals(1000.0, transactions.get(0).getBalance());
        assertEquals(2L, transactions.get(1).getId());
        assertEquals(2000.0, transactions.get(1).getBalance());
    }
}