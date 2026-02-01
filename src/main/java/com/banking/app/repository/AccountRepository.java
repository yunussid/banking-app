package com.banking.app.repository;

import com.banking.app.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
    List<Account> findByAccountHolderName(String accountHolderName);
    List<Account> findByEmail(String email);
    List<Account> findByIsActive(Boolean isActive);
}

