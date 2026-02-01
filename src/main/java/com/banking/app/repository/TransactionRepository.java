package com.banking.app.repository;

import com.banking.app.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    /**
     * Retrieve all transactions for an account ordered by date in descending order
     * @param accountId - Account ID
     * @return List of transactions ordered by latest first
     */
    List<Transaction> findByAccountIdOrderByTransactionDateDesc(Long accountId);
}

