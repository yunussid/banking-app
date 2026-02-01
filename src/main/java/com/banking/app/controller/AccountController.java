package com.banking.app.controller;

import com.banking.app.dto.AccountDto;
import com.banking.app.dto.DepositRequest;
import com.banking.app.dto.WithdrawRequest;
import com.banking.app.dto.TransferFundsRequest;
import com.banking.app.dto.TransferResponse;
import com.banking.app.dto.TransactionDto;
import com.banking.app.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
@AllArgsConstructor
public class AccountController {

    private AccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<AccountDto> createAccount(@Valid @RequestBody AccountDto accountDto) {
        AccountDto createdAccount = accountService.createAccount(accountDto);
        return new ResponseEntity<>(createdAccount, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccount(@PathVariable Long id) {
        Optional<AccountDto> account = accountService.getAccountById(id);
        return account.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/by-number/{accountNumber}")
    public ResponseEntity<AccountDto> getAccountByNumber(@PathVariable String accountNumber) {
        Optional<AccountDto> account = accountService.getAccountByAccountNumber(accountNumber);
        return account.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts() {
        List<AccountDto> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/by-holder/{accountHolderName}")
    public ResponseEntity<List<AccountDto>> getAccountsByHolderName(@PathVariable String accountHolderName) {
        List<AccountDto> accounts = accountService.getAccountsByHolderName(accountHolderName);
        return ResponseEntity.ok(accounts);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountDto> updateAccount(@PathVariable Long id, @Valid @RequestBody AccountDto accountDto) {
        // Create new AccountDto with the correct ID since Records are immutable
        AccountDto updatedDto = new AccountDto(
            id,
            accountDto.accountNumber(),
            accountDto.accountHolderName(),
            accountDto.accountType(),
            accountDto.balance(),
            accountDto.email(),
            accountDto.phoneNumber(),
            accountDto.createdAt(),
            accountDto.updatedAt(),
            accountDto.isActive()
        );
        AccountDto updatedAccount = accountService.updateAccount(updatedDto);
        return ResponseEntity.ok(updatedAccount);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> depositAmount(@PathVariable Long id, @Valid @RequestBody DepositRequest depositRequest) {
        AccountDto updatedAccount = accountService.depositAmount(id, depositRequest.getAmount());
        return ResponseEntity.ok(updatedAccount);
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdrawAmount(@PathVariable Long id, @Valid @RequestBody WithdrawRequest withdrawRequest) {
        AccountDto updatedAccount = accountService.withdrawAmount(id, withdrawRequest.getAmount());
        return ResponseEntity.ok(updatedAccount);
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transferFunds(@Valid @RequestBody TransferFundsRequest transferRequest) {
        TransferResponse transferResponse = accountService.transferFunds(transferRequest);
        return new ResponseEntity<>(transferResponse, HttpStatus.OK);
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionDto>> getAccountTransactions(@PathVariable Long id) {
        List<TransactionDto> transactions = accountService.getAccountTransactions(id);
        return ResponseEntity.ok(transactions);
    }
}

