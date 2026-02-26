package com.bookKeeping.bookKeeping.service;


import com.bookKeeping.bookKeeping.criteria.TransactionCriteria;
import com.bookKeeping.bookKeeping.dto.ResponseTransactionDTO;
import com.bookKeeping.bookKeeping.dto.TransactionDTO;
import com.bookKeeping.bookKeeping.exception.AccountNotFoundException;
import com.bookKeeping.bookKeeping.exception.InsufficientFundsException;
import com.bookKeeping.bookKeeping.exception.SameAccountException;
import com.bookKeeping.bookKeeping.mappers.TransactionMapper;
import com.bookKeeping.bookKeeping.model.Account;
import com.bookKeeping.bookKeeping.model.Transaction;
import com.bookKeeping.bookKeeping.repository.AccountRepository;
import com.bookKeeping.bookKeeping.repository.TransactionRepository;
import com.bookKeeping.bookKeeping.specification.TransactionSpecification;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final AccountRepository accountRepository;

    public TransactionService(TransactionRepository transactionRepository, TransactionMapper transactionMapper, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
        this.accountRepository = accountRepository;
    }

    @Transactional
    public ResponseTransactionDTO transferMoney(TransactionDTO dto){


        if(dto.amount().compareTo(BigDecimal.ZERO) <= 0 ) throw new IllegalArgumentException("amount  must be > 0");
        if(dto.from_account_id().equals(dto.to_account_id()))
            throw new SameAccountException("cannot transfer to same account id");
           // throw new IllegalArgumentException("cannot transfer to same account ");



        Integer first = dto.from_account_id() < dto.to_account_id() ? dto.from_account_id() : dto.to_account_id();
        Integer second = dto.from_account_id() < dto.to_account_id() ? dto.to_account_id(): dto.from_account_id();


        Account a1 = accountRepository.findByAccountId(first).orElseThrow(() -> new AccountNotFoundException(first));
        Account a2 = accountRepository.findByAccountId(second).orElseThrow(() -> new AccountNotFoundException(second));

        Account from =  dto.from_account_id().equals(a1.getAccount_id()) ? a1: a2;
        Account to =  dto.to_account_id().equals(a1.getAccount_id()) ? a1: a2;


        //check if balance is plausible for deduction
        if(from.getBalance().compareTo(dto.amount()) < 0){
            throw new InsufficientFundsException("insufficient funds");
            //throw new IllegalStateException("insufficient funds");
        }

      //  from.setBalance(from.getBalance().subtract(dto.amount()));
        from.setBalance(from.getBalance().subtract(dto.amount()));
        to.setBalance(to.getBalance().add(dto.amount()));
        Transaction savedTransaction = Optional.of(dto)
                .map(transactionMapper::toTransaction)
                .map(transactionRepository::save)
                .orElse(null);

        // Transaction  savedTransaction =transactionRepository.save(transactionMapper.toTransaction(dto));

        //to be coded
        //create a transaction record
        //remove amount
        //   verify first if the amount is doable with the current balance
        // if yes remove the amount. if no send a response its not possible try another amount lower or reload the balance
        //add ammount - balance to user
       // return null;
        return transactionMapper.toResponseTransaction(savedTransaction);
    }

    public List<Transaction> findTransactionsWithCriteriaNoPaging(TransactionCriteria criteria){
        return transactionRepository.findAll(TransactionSpecification.withSearchCriteria(criteria));
    }


    /// pagination offset functionalities
    public Page<Transaction> displayTransactionWithPaging(TransactionCriteria criteria,
                                                          Pageable pageable){
        var pagedTransaction = transactionRepository.findAll(TransactionSpecification.withSearchCriteria(criteria));
        return transactionRepository.findAll(TransactionSpecification.withSearchCriteria(criteria),pageable);

    }
}
