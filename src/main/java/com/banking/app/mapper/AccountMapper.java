package com.banking.app.mapper;

import com.banking.app.dto.AccountDto;
import com.banking.app.entity.Account;

public class AccountMapper {

    /**
     * Converts AccountDto Record to Account Entity
     */
    public static Account mapToEntity(AccountDto accountDto) {
        if (accountDto == null) {
            return null;
        }
        Account account = new Account();
        account.setAccountId(accountDto.accountId());
        account.setAccountNumber(accountDto.accountNumber());
        account.setAccountHolderName(accountDto.accountHolderName());
        account.setAccountType(accountDto.accountType());
        account.setEmail(accountDto.email());
        account.setBalance(accountDto.balance());
        account.setPhoneNumber(accountDto.phoneNumber());
        account.setIsActive(accountDto.isActive());
        return account;
    }

    /**
     * Converts Account Entity to AccountDto Record
     */
    public static AccountDto mapToDto(Account account) {
        if (account == null) {
            return null;
        }
        return new AccountDto(
            account.getAccountId(),
            account.getAccountNumber(),
            account.getAccountHolderName(),
            account.getAccountType(),
            account.getBalance(),
            account.getEmail(),
            account.getPhoneNumber(),
            account.getCreatedAt(),
            account.getUpdatedAt(),
            account.getIsActive()
        );
    }
}






