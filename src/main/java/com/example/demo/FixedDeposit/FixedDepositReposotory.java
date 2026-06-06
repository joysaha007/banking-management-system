package com.example.demo.FixedDeposit;


import com.example.demo.Account.Account;
import com.example.demo.Transaction.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface FixedDepositReposotory extends JpaRepository<FixedDeposit, Long> {

    boolean existsByFdNumber(String fdNumber);
    Optional<FixedDeposit> findByFdNumber(String fdNumber);
    List<FixedDeposit> findByStatus(String status);
    @Query(value = "SELECT * FROM fixed_deposit ORDER BY id DESC LIMIT 1", nativeQuery = true)
    FixedDeposit findTopFDAccount();

}
