package com.bookKeeping.bookKeeping.exception;

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(Integer accountId) {
        super("Account with ID " + accountId + " was not found");
    }
}