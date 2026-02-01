package com.banking.app.mapper;

import com.banking.app.dto.TransactionDto;
import com.banking.app.entity.Transaction;

public class TransactionMapper {

    /**
     * Convert Transaction entity to TransactionDto record
     */
    public static TransactionDto mapToDto(Transaction transaction) {
        if (transaction == null) {
            return null;
        }
        return new TransactionDto(
            transaction.getTransactionId(),
            transaction.getAccountId(),
            transaction.getTransactionType(),
            transaction.getAmount(),
            transaction.getDescription(),
            transaction.getBalanceAfter(),
            transaction.getTransactionDate(),
            transaction.getStatus(),
            transaction.getReferenceId()
        );
    }

    /**
     * Convert TransactionDto record to Transaction entity
     */
    public static Transaction mapToEntity(TransactionDto transactionDto) {
        if (transactionDto == null) {
            return null;
        }
        Transaction transaction = new Transaction();
        transaction.setTransactionId(transactionDto.transactionId());
        transaction.setAccountId(transactionDto.accountId());
        transaction.setTransactionType(transactionDto.transactionType());
        transaction.setAmount(transactionDto.amount());
        transaction.setDescription(transactionDto.description());
        transaction.setBalanceAfter(transactionDto.balanceAfter());
        transaction.setTransactionDate(transactionDto.transactionDate());
        transaction.setStatus(transactionDto.status());
        transaction.setReferenceId(transactionDto.referenceId());
        return transaction;
    }
}

