package com.banking.app.service;

import com.banking.app.dto.AccountDto;
import com.banking.app.dto.TransactionDto;
import com.banking.app.dto.TransferResponse;
import com.banking.app.dto.TransferFundsRequest;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);
    Optional<AccountDto> getAccountById(Long accountId);
    Optional<AccountDto> getAccountByAccountNumber(String accountNumber);
    List<AccountDto> getAllAccounts();
    List<AccountDto> getAccountsByHolderName(String accountHolderName);
    AccountDto updateAccount(AccountDto accountDto);
    void deleteAccount(Long accountId);

    /**
     * Deposit amount to account
     * @param accountId - Account ID
     * @param amount - Amount to deposit
     * @return Updated AccountDto with new balance
     */
    AccountDto depositAmount(Long accountId, BigDecimal amount);

    /**
     * Withdraw amount from account
     * @param accountId - Account ID
     * @param amount - Amount to withdraw
     * @return Updated AccountDto with new balance
     */
    AccountDto withdrawAmount(Long accountId, BigDecimal amount);

    /**
     * Transfer funds from one account to another
     * @param transferRequest - Transfer details (fromAccountId, toAccountId, amount, description)
     * @return TransferResponse with transfer details and updated account information
     */
    TransferResponse transferFunds(TransferFundsRequest transferRequest);

    /**
     * Get transaction history for an account
     * @param accountId - Account ID
     * @return List of transactions ordered by latest first
     */
    List<TransactionDto> getAccountTransactions(Long accountId);
}

