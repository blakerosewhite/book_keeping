package com.bookKeeping.bookKeeping.controller;

import com.bookKeeping.bookKeeping.dto.AccountDTO;
import com.bookKeeping.bookKeeping.dto.ResponseAccountDTO;
import com.bookKeeping.bookKeeping.service.AccountService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/account")
public class AccountController {
    @Autowired
    private AccountService accountService;



    //validate controller value
    @PostMapping
    public ResponseEntity<ResponseAccountDTO> addAccount(@Valid @RequestBody AccountDTO dto) {
        ResponseAccountDTO saveAccount = accountService.addAccount(dto);
        return  new ResponseEntity<>(saveAccount, HttpStatus.CREATED);
    }


    //balance
    @GetMapping("{id}")
    public ResponseEntity<ResponseAccountDTO> getAccountBalance(@PathVariable
                                                                    @Positive(message = "Account ID must be a positive number")
                                                                    Integer id) {
        ResponseAccountDTO getBalance = accountService.getBalanceById(id);
        return  new ResponseEntity<>(getBalance, HttpStatus.CREATED);
    }




}
