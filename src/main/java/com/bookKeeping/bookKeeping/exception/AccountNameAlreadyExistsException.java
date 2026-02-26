package com.bookKeeping.bookKeeping.exception;

public class AccountNameAlreadyExistsException extends RuntimeException {
    public AccountNameAlreadyExistsException(String name) {
        super("Account name already exists: " + name);
    }
}
