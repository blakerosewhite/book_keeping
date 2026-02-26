package com.bookKeeping.bookKeeping.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

@Entity

@Table(name = "account")
public class Account {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="account_id")
    private Integer account_id;
    @Column(name="name")
    private String  name;
    @Column(name="balance")
    private BigDecimal balance;
    @Column(name="created_at")
    @CreationTimestamp
    private ZonedDateTime created_at;


    @JsonIgnore
    @JsonManagedReference
    @OneToMany( mappedBy = "fromAccount",cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private List<Transaction> fromAccount;


    @JsonIgnore
    @JsonManagedReference
    @OneToMany( mappedBy = "toAccount",cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private List<Transaction> toAccount;


    public Account() {
    }

    public Account(Integer account_id, String name, BigDecimal balance) {
        this.account_id = account_id;
        this.name = name;
        this.balance = balance;
    }

    public Account(Integer account_id, String name, BigDecimal balance, ZonedDateTime created_at, List<Transaction> fromAccount, List<Transaction> toAccount) {
        this.account_id = account_id;
        this.name = name;
        this.balance = balance;
        this.created_at = created_at;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
    }

    public List<Transaction> getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(List<Transaction> fromAccount) {
        this.fromAccount = fromAccount;
    }

    public List<Transaction> getToAccount() {
        return toAccount;
    }

    public void setToAccount(List<Transaction> toAccount) {
        this.toAccount = toAccount;
    }

    public Integer getAccount_id() {
        return account_id;
    }

    public void setAccount_id(Integer account_id) {
        this.account_id = account_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public ZonedDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(ZonedDateTime created_at) {
        this.created_at = created_at;
    }

}
