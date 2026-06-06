package com.example.demo.Account;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account,Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
    List<Account> findByAccountTypeAndAccountStatus(
            String accountType,
            String accountStatus
    );
    @Query(value = "SELECT * FROM account where account_number like '%ACC%' ORDER BY id DESC LIMIT 1", nativeQuery = true)
    Account findTopAccount();
}
