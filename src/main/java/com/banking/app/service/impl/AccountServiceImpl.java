package com.banking.app.service.impl;

import com.banking.app.dto.AccountDto;
import com.banking.app.dto.TransactionDto;
import com.banking.app.dto.TransferResponse;
import com.banking.app.dto.TransferFundsRequest;
import com.banking.app.entity.Account;
import com.banking.app.entity.Transaction;
import com.banking.app.exception.AccountException;
import com.banking.app.mapper.AccountMapper;
import com.banking.app.mapper.TransactionMapper;
import com.banking.app.repository.AccountRepository;
import com.banking.app.repository.TransactionRepository;
import com.banking.app.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToEntity(accountDto);
        account.setIsActive(true);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToDto(savedAccount);
    }

    @Override
    public Optional<AccountDto> getAccountById(Long accountId) {
        return accountRepository.findById(accountId)
                .map(AccountMapper::mapToDto);
    }

    @Override
    public Optional<AccountDto> getAccountByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .map(AccountMapper::mapToDto);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(AccountMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AccountDto> getAccountsByHolderName(String accountHolderName) {
        return accountRepository.findByAccountHolderName(accountHolderName).stream()
                .map(AccountMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccountDto updateAccount(AccountDto accountDto) {
        Account account = accountRepository.findById(accountDto.accountId())
                .orElseThrow(() -> new AccountException("ACCOUNT_NOT_FOUND",
                    "Account not found with ID: " + accountDto.accountId()));

        account.setAccountHolderName(accountDto.accountHolderName());
        account.setAccountType(accountDto.accountType());
        account.setBalance(accountDto.balance());
        account.setEmail(accountDto.email());
        account.setPhoneNumber(accountDto.phoneNumber());

        Account updatedAccount = accountRepository.save(account);
        return AccountMapper.mapToDto(updatedAccount);
    }

    @Override
    public void deleteAccount(Long accountId) {
        accountRepository.deleteById(accountId);
    }

    @Override
    public AccountDto depositAmount(Long accountId, java.math.BigDecimal amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountException("ACCOUNT_NOT_FOUND",
                    "Account not found with ID: " + accountId));

        if (amount.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new AccountException("INVALID_AMOUNT",
                "Deposit amount must be greater than 0");
        }

        account.setBalance(account.getBalance().add(amount));
        Account updatedAccount = accountRepository.save(account);

        // Log transaction
        Transaction transaction = new Transaction();
        transaction.setAccountId(accountId);
        transaction.setTransactionType("DEPOSIT");
        transaction.setAmount(amount);
        transaction.setDescription("Deposit to account");
        transaction.setBalanceAfter(updatedAccount.getBalance());
        transaction.setStatus("SUCCESS");
        transactionRepository.save(transaction);

        return AccountMapper.mapToDto(updatedAccount);
    }

    @Override
    public AccountDto withdrawAmount(Long accountId, java.math.BigDecimal amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountException("ACCOUNT_NOT_FOUND",
                    "Account not found with ID: " + accountId));

        if (amount.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new AccountException("INVALID_AMOUNT",
                "Withdraw amount must be greater than 0");
        }

        if (account.getBalance().compareTo(amount) < 0) {
            throw new AccountException("INSUFFICIENT_BALANCE",
                "Insufficient balance. Current balance: " + account.getBalance());
        }

        account.setBalance(account.getBalance().subtract(amount));
        Account updatedAccount = accountRepository.save(account);

        // Log transaction
        Transaction transaction = new Transaction();
        transaction.setAccountId(accountId);
        transaction.setTransactionType("WITHDRAWAL");
        transaction.setAmount(amount);
        transaction.setDescription("Withdrawal from account");
        transaction.setBalanceAfter(updatedAccount.getBalance());
        transaction.setStatus("SUCCESS");
        transactionRepository.save(transaction);

        return AccountMapper.mapToDto(updatedAccount);
    }

    @Override
    public TransferResponse transferFunds(TransferFundsRequest transferRequest) {
        // Validate transfer amount
        if (transferRequest.getAmount().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new AccountException("INVALID_AMOUNT",
                "Transfer amount must be greater than 0");
        }

        // Check if from and to accounts are same
        if (transferRequest.getFromAccountId().equals(transferRequest.getToAccountId())) {
            throw new AccountException("INVALID_TRANSFER",
                "Cannot transfer funds to the same account");
        }

        // Get from account
        Account fromAccount = accountRepository.findById(transferRequest.getFromAccountId())
                .orElseThrow(() -> new AccountException("SOURCE_ACCOUNT_NOT_FOUND",
                    "Source account not found with ID: " + transferRequest.getFromAccountId()));

        // Get to account
        Account toAccount = accountRepository.findById(transferRequest.getToAccountId())
                .orElseThrow(() -> new AccountException("DESTINATION_ACCOUNT_NOT_FOUND",
                    "Destination account not found with ID: " + transferRequest.getToAccountId()));

        // Check if from account has sufficient balance
        if (fromAccount.getBalance().compareTo(transferRequest.getAmount()) < 0) {
            throw new AccountException("INSUFFICIENT_BALANCE",
                "Insufficient balance. Current balance: " + fromAccount.getBalance());
        }

        // Generate transfer ID
        String transferId = UUID.randomUUID().toString();

        // Deduct amount from source account
        fromAccount.setBalance(fromAccount.getBalance().subtract(transferRequest.getAmount()));

        // Add amount to destination account
        toAccount.setBalance(toAccount.getBalance().add(transferRequest.getAmount()));

        // Save both accounts
        Account savedFromAccount = accountRepository.save(fromAccount);
        Account savedToAccount = accountRepository.save(toAccount);

        // Log transaction for source account (TRANSFER_OUT)
        Transaction fromTransaction = new Transaction();
        fromTransaction.setAccountId(transferRequest.getFromAccountId());
        fromTransaction.setTransactionType("TRANSFER_OUT");
        fromTransaction.setAmount(transferRequest.getAmount());
        fromTransaction.setDescription("Transfer to account " + transferRequest.getToAccountId());
        fromTransaction.setBalanceAfter(savedFromAccount.getBalance());
        fromTransaction.setStatus("SUCCESS");
        fromTransaction.setReferenceId(transferId);
        transactionRepository.save(fromTransaction);

        // Log transaction for destination account (TRANSFER_IN)
        Transaction toTransaction = new Transaction();
        toTransaction.setAccountId(transferRequest.getToAccountId());
        toTransaction.setTransactionType("TRANSFER_IN");
        toTransaction.setAmount(transferRequest.getAmount());
        toTransaction.setDescription("Transfer from account " + transferRequest.getFromAccountId());
        toTransaction.setBalanceAfter(savedToAccount.getBalance());
        toTransaction.setStatus("SUCCESS");
        toTransaction.setReferenceId(transferId);
        transactionRepository.save(toTransaction);

        // Create transfer response
        TransferResponse transferResponse = new TransferResponse();
        transferResponse.setTransferId(transferId);
        transferResponse.setFromAccountId(transferRequest.getFromAccountId());
        transferResponse.setToAccountId(transferRequest.getToAccountId());
        transferResponse.setAmount(transferRequest.getAmount());
        transferResponse.setDescription(transferRequest.getDescription());
        transferResponse.setTransferDate(LocalDateTime.now());
        transferResponse.setStatus("SUCCESS");
        transferResponse.setFromAccount(AccountMapper.mapToDto(savedFromAccount));
        transferResponse.setToAccount(AccountMapper.mapToDto(savedToAccount));

        return transferResponse;
    }

    @Override
    public List<TransactionDto> getAccountTransactions(Long accountId) {
        // Check if account exists
        accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountException("ACCOUNT_NOT_FOUND",
                    "Account not found with ID: " + accountId));

        // Get transactions ordered by latest first
        return transactionRepository.findByAccountIdOrderByTransactionDateDesc(accountId)
                .stream()
                .map(TransactionMapper::mapToDto)
                .collect(Collectors.toList());
    }
}

