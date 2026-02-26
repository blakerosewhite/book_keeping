package com.bookKeeping.bookKeeping.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.ZonedDateTime;

@Entity
@Table(name ="transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="transaction_id")
    private Integer  transaction_id;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="from_account_id")
    private Account fromAccount;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="to_account_id")
    private Account toAccount;


    @Column(name="amount")
    private Double amount;


    @Column(name="transfer_date")
    @CreationTimestamp
    private ZonedDateTime transferDate;

    public Transaction() {
    }

    public Transaction(Integer transaction_id, Account fromAccount, Account toAccount, Double amount, ZonedDateTime transferDate) {
        this.transaction_id = transaction_id;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.transferDate = transferDate;
    }

    public Integer getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(Integer transaction_id) {
        this.transaction_id = transaction_id;
    }

    public Account getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(Account fromAccount) {
        this.fromAccount = fromAccount;
    }

    public Account getToAccount() {
        return toAccount;
    }

    public void setToAccount(Account toAccount) {
        this.toAccount = toAccount;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public ZonedDateTime getTransferDate() {
        return transferDate;
    }

    public void setTransferDate(ZonedDateTime transferDate) {
        this.transferDate = transferDate;
    }
}
