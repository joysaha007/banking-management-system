package com.example.demo.Transaction;

import com.example.demo.Account.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    List<Transaction> findByFromAccIdOrToAccId(String fromAccId, String toAccId);
    String findByToAccId(String toAccId);

}
