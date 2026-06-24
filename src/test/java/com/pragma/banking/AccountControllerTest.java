package com.pragma.banking;

import com.pragma.banking.api.AccountController;
import com.pragma.banking.model.AccountDTO;
import com.pragma.banking.service.AccountService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@WebMvcTest(AccountController.class)
public class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountService accountService;

    @Test
    public void getAccountBalance() throws Exception {
        AccountDTO accountDTO = new AccountDTO(1L, 1000.0);
        Mockito.when(accountService.getAccountBalance(1L)).thenReturn(accountDTO);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/accounts/1"))
               .andExpect(MockMvcResultMatchers.status().isOk())
               .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1))
               .andExpect(MockMvcResultMatchers.jsonPath("$.balance").value(1000.0));
    }

    @Test
    public void getTransactions() throws Exception {
        AccountDTO accountDTO1 = new AccountDTO(1L, 1000.0);
        AccountDTO accountDTO2 = new AccountDTO(2L, 2000.0);
        Mockito.when(accountService.getTransactions()).thenReturn(List.of(accountDTO1, accountDTO2));

        mockMvc.perform(MockMvcRequestBuilders.get("/api/accounts"))
               .andExpect(MockMvcResultMatchers.status().isOk())
               .andExpect(MockMvcResultMatchers.jsonPath("$.[0].id").value(1))
               .andExpect(MockMvcResultMatchers.jsonPath("$.[0].balance").value(1000.0))
               .andExpect(MockMvcResultMatchers.jsonPath("$.[1].id").value(2))
               .andExpect(MockMvcResultMatchers.jsonPath("$.[1].balance").value(2000.0));
    }
}