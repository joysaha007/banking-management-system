package com.example.demo.Loan;

import com.example.demo.FixedDeposit.FixedDeposit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LoanReposotory extends JpaRepository<Loan, Long> {

    boolean existsByLoanNumber(String loanNumber);
    boolean existsByAccountNumber(String accountNumber);
    boolean existsByAccountNumberAndLoanStatus(
            String accountNumber,
            String loanStatus
    );
    Optional<Loan> findByLoanNumber(String loanNumber);
    List<Loan> findByLoanStatus(String loanStatus);
    List<Loan> findByAccountNumber(String accountNumber);
    List<Loan> findByAccountNumberAndLoanStatus(
            String accountNumber,
            String loanStatus
    );
    @Query(value = "SELECT * FROM loan ORDER BY id DESC LIMIT 1", nativeQuery = true)
    Loan findTopLoanAccount();
}
