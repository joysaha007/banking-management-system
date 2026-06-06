package com.example.demo.FixedDeposit;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
public class FixedDeposit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String fdNumber;
    @Column(nullable = false)
    private String accountNumber;
    @Column(nullable = false)
    private Float amount;
    @Column(nullable = false)
    private Float interestRate;
    @Column(nullable = false)
    private LocalDate startDate;
    @Column(nullable = false)
    private LocalDate maturityDate;
    private String status;
    private Float maturityAmount;
    private LocalDate breakDate;
    private Float payableAmount;

    public LocalDate getBreakDate() {
        return breakDate;
    }

    public void setBreakDate(LocalDate breakDate) {
        this.breakDate = breakDate;
    }

    public Float getPayableAmount() {
        return payableAmount;
    }

    public void setPayableAmount(Float payableAmount) {
        this.payableAmount = payableAmount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFdNumber() {
        return fdNumber;
    }

    public void setFdNumber(String fdNumber) {
        this.fdNumber = fdNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Float getAmount() {
        return amount;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }

    public Float getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Float interestRate) {
        this.interestRate = interestRate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public void setMaturityDate(LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Float getMaturityAmount() {
        return maturityAmount;
    }

    public void setMaturityAmount(Float maturityAmount) {
        this.maturityAmount = maturityAmount;
    }

    public FixedDeposit() {
    }

    public FixedDeposit(Long id, String fdNumber, String accountNumber, Float amount, Float interestRate, LocalDate startDate, LocalDate maturityDate, String status, Float maturityAmount, LocalDate breakDate, Float payableAmount) {
        this.id = id;
        this.fdNumber = fdNumber;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.interestRate = interestRate;
        this.startDate = startDate;
        this.maturityDate = maturityDate;
        this.status = status;
        this.maturityAmount = maturityAmount;
        this.breakDate = breakDate;
        this.payableAmount = payableAmount;
    }
}
