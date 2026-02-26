package com.bookKeeping.bookKeeping.controller;


import com.bookKeeping.bookKeeping.criteria.TransactionCriteria;
import com.bookKeeping.bookKeeping.dto.AccountDTO;
import com.bookKeeping.bookKeeping.dto.ResponseAccountDTO;
import com.bookKeeping.bookKeeping.dto.ResponseTransactionDTO;
import com.bookKeeping.bookKeeping.dto.TransactionDTO;
import com.bookKeeping.bookKeeping.model.Transaction;
import com.bookKeeping.bookKeeping.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/transaction")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<ResponseTransactionDTO> transferMoney(@Valid @RequestBody TransactionDTO dto) {

        ResponseTransactionDTO saveAccount = transactionService.transferMoney(dto);
        return  new ResponseEntity<>(saveAccount, HttpStatus.CREATED);


       // return null;
    }
    /// transaction list
    @GetMapping
    public List<Transaction> displayTransactionWithoutPaging(
            @ModelAttribute TransactionCriteria criteria) {
        return transactionService.findTransactionsWithCriteriaNoPaging(criteria);
    }

    //pagination functionalities offset
    @GetMapping("listPage")
    public ResponseEntity<Page<Transaction>> displayTransactionWithPaging(@ModelAttribute TransactionCriteria criteria){

        String sortField = criteria.getSort()[1];
        String sortDirection = criteria.getSort()[1];
        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc")?Sort.Direction.ASC:Sort.Direction.DESC;
        Sort sortOrder = Sort.by(direction,sortField);

        Pageable pageable = PageRequest.of(criteria.getPage(),criteria.getSize(),sortOrder);
        Page<Transaction> page = transactionService.displayTransactionWithPaging(criteria,pageable);
        return new ResponseEntity<>(page, HttpStatus.OK);
    }




}
