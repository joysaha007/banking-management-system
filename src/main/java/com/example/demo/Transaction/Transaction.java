package com.example.demo.Transaction;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Transaction {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String fromAccId;
    private String toAccId;
    private Float amount;
    private String tranType;//Deposit/Withdraw/Transfer
    @CreationTimestamp
    private LocalDate tranDate;
    private String status; //Success/Failed

    public Transaction() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFromAccId() {
        return fromAccId;
    }

    public void setFromAccId(String fromAccId) {
        this.fromAccId = fromAccId;
    }

    public String getToAccId() {
        return toAccId;
    }

    public void setToAccId(String toAccId) {
        this.toAccId = toAccId;
    }

    public Float getAmount() {
        return amount;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }

    public String getTranType() {
        return tranType;
    }

    public void setTranType(String tranType) {
        this.tranType = tranType;
    }

    public LocalDate getTranDate() {
        return tranDate;
    }

    public void setTranDate(LocalDate tranDate) {
        this.tranDate = tranDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Transaction(Long id, String fromAccId, String toAccId, Float amount, String tranType, LocalDate tranDate, String status) {
        this.id = id;
        this.fromAccId = fromAccId;
        this.toAccId = toAccId;
        this.amount = amount;
        this.tranType = tranType;
        this.tranDate = tranDate;
        this.status = status;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", fromAccId='" + fromAccId + '\'' +
                ", toAccId='" + toAccId + '\'' +
                ", amount=" + amount +
                ", tranType='" + tranType + '\'' +
                ", tranDate=" + tranDate +
                ", status='" + status + '\'' +
                '}';
    }
}
