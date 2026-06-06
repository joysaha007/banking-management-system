package com.example.demo.Loan;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private  String loanNumber;
    @Column(nullable = false)
    private String accountNumber;
    @Column(nullable = false)
    private Float amount;
    @Column(nullable = false)
    private Float interestRate;
    private Integer totalInstallment;
    private Float monthlyInstallment;
    private Float remainingAmount;
    private Float totalPayableAmount;
    private String loanStatus;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate nextDueDate;
    private Float penaltyAmount;
    private Integer paidInstallments;
    private Integer remainingInstallments;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLoanNumber() {
        return loanNumber;
    }

    public void setLoanNumber(String loanNumber) {
        this.loanNumber = loanNumber;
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

    public Integer getTotalInstallment() {
        return totalInstallment;
    }

    public void setTotalInstallment(Integer totalInstallment) {
        this.totalInstallment = totalInstallment;
    }

    public Float getMonthlyInstallment() {
        return monthlyInstallment;
    }

    public void setMonthlyInstallment(Float monthlyInstallment) {
        this.monthlyInstallment = monthlyInstallment;
    }

    public Float getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(Float remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public Float getTotalPayableAmount() {
        return totalPayableAmount;
    }

    public void setTotalPayableAmount(Float totalPayableAmount) {
        this.totalPayableAmount = totalPayableAmount;
    }

    public String getLoanStatus() {
        return loanStatus;
    }

    public void setLoanStatus(String loanStatus) {
        this.loanStatus = loanStatus;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalDate getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(LocalDate nextDueDate) {
        this.nextDueDate = nextDueDate;
    }

    public Float getPenaltyAmount() {
        return penaltyAmount;
    }

    public void setPenaltyAmount(Float penaltyAmount) {
        this.penaltyAmount = penaltyAmount;
    }

    public Integer getPaidInstallments() {
        return paidInstallments;
    }

    public void setPaidInstallments(Integer paidInstallments) {
        this.paidInstallments = paidInstallments;
    }

    public Integer getRemainingInstallments() {
        return remainingInstallments;
    }

    public void setRemainingInstallments(Integer remainingInstallments) {
        this.remainingInstallments = remainingInstallments;
    }

    public Loan() {
    }

    public Loan(Long id, String loanNumber, String accountNumber, Float amount, Float interestRate, Integer totalInstallment, Float monthlyInstallment, Float remainingAmount, Float totalPayableAmount, String loanStatus, LocalDate startDate, LocalDate endDate, LocalDate nextDueDate, Float penaltyAmount, Integer paidInstallments, Integer remainingInstallments) {
        this.id = id;
        this.loanNumber = loanNumber;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.interestRate = interestRate;
        this.totalInstallment = totalInstallment;
        this.monthlyInstallment = monthlyInstallment;
        this.remainingAmount = remainingAmount;
        this.totalPayableAmount = totalPayableAmount;
        this.loanStatus = loanStatus;
        this.startDate = startDate;
        this.endDate = endDate;
        this.nextDueDate = nextDueDate;
        this.penaltyAmount = penaltyAmount;
        this.paidInstallments = paidInstallments;
        this.remainingInstallments = remainingInstallments;
    }
}

