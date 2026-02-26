package com.bookKeeping.bookKeeping.service;

import com.bookKeeping.bookKeeping.dto.AccountDTO;
import com.bookKeeping.bookKeeping.dto.ResponseAccountDTO;
import com.bookKeeping.bookKeeping.exception.AccountNameAlreadyExistsException;
import com.bookKeeping.bookKeeping.exception.AccountNotFoundException;
import com.bookKeeping.bookKeeping.mappers.AccountMapper;
import com.bookKeeping.bookKeeping.repository.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService {
    private final AccountRepository accountRepo;
    private final AccountMapper accountMapper;
    public AccountService(AccountRepository accountRepo, AccountMapper accountMapper) {
        this.accountRepo = accountRepo;
        this.accountMapper = accountMapper;
    }
    @Transactional
    public ResponseAccountDTO addAccount(AccountDTO dto){

        String name = dto.name().trim();
        if(!name.matches("^[A-Za-z ]+$")){
            throw new IllegalArgumentException("name must contain letters/spaces");
        }
        if (dto.balance() == null) {
            throw new IllegalArgumentException("Balance is required");
        }

        if (dto.balance().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        if (accountRepo.existsByNameIgnoreCase(name)) {
            throw new AccountNameAlreadyExistsException(name);
        }

       var saveAccount = accountRepo.save(accountMapper.toAccount(dto));
       return  accountMapper.toResponseAccount(saveAccount) ;
    }

    //id searching
    public ResponseAccountDTO getBalanceById(Integer id){
        return accountRepo.findById(id)
                .map(accountMapper::toResponseAccount)
                .orElseThrow(() -> new AccountNotFoundException(id));
    }}
