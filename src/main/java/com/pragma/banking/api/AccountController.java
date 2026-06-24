package com.pragma.banking.api;

import com.pragma.banking.model.AccountDTO;
import com.pragma.banking.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @GetMapping("/{id}")
    @Operation(summary = "Consultar saldo de una cuenta por ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Saldo consultado exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AccountDTO.class))),
        @ApiResponse(responseCode = "404", description = "Cuenta no encontrada")
    })
    public ResponseEntity<AccountDTO> getAccountBalance(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.getAccountBalance(id));
    }

    @GetMapping
    @Operation(summary = "Listar transacciones de todas las cuentas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Transacciones listadas exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AccountDTO.class, type = "array"))),
        @ApiResponse(responseCode = "404", description = "No se encontraron transacciones")
    })
    public ResponseEntity<List<AccountDTO>> getTransactions() {
        return ResponseEntity.ok(accountService.getTransactions());
    }
}