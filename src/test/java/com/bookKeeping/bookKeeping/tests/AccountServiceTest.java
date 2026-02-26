package com.bookKeeping.bookKeeping.tests;


import com.bookKeeping.bookKeeping.dto.AccountDTO;
import com.bookKeeping.bookKeeping.dto.ResponseAccountDTO;
import com.bookKeeping.bookKeeping.exception.AccountNameAlreadyExistsException;
import com.bookKeeping.bookKeeping.exception.AccountNotFoundException;
import com.bookKeeping.bookKeeping.mappers.AccountMapper;
import com.bookKeeping.bookKeeping.model.Account;
import com.bookKeeping.bookKeeping.repository.AccountRepository;
import com.bookKeeping.bookKeeping.service.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AccountServiceTest {

    @Mock
    AccountRepository accountRepository;
    AccountMapper accountMapper = Mappers.getMapper(AccountMapper.class);
    AccountService accountService;

    @Mock
    AccountMapper accountMapper2;

    @BeforeEach
    void setup() {
        accountService = new AccountService(accountRepository, accountMapper);
    }


    @Test
    void createAccount_success_savesAccount(){

        var  mikazuki = new AccountDTO("Mikazuki",new BigDecimal(500));

        when(accountRepository.existsByNameIgnoreCase("Mikazuki")).thenReturn(false);
        when(accountRepository.save(any(Account.class)))
                .thenAnswer( inv -> {
                   Account  mika = inv.getArgument(0);
                   return new Account(mika.getAccount_id(),mika.getName(),mika.getBalance());
                });

        ResponseAccountDTO saved = accountService.addAccount(mikazuki);


        assertNotNull(saved);
        assertEquals("Mikazuki",saved.name());
        assertEquals(new BigDecimal(500),saved.balance());

        ArgumentCaptor<Account> captor = ArgumentCaptor.forClass(Account.class);
        verify(accountRepository).save(captor.capture());
        Account passed = captor.getValue();
        assertNull(passed.getAccount_id());
        assertEquals("Mikazuki",passed.getName());
        assertEquals(new BigDecimal(500),passed.getBalance());

    }
    @Test  //catching invalid inputt for balance
    void createAccount_invalidBalance(){

        var orga = new AccountDTO("Orga", new BigDecimal("-1.00"));

        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> accountService.addAccount(orga)
        );
        assertTrue(e.getMessage().toLowerCase().contains("balance"));
      //  assertEquals("Account name already exists: Orga", e.getMessage());

        verify(accountRepository,never()).existsByNameIgnoreCase(anyString());
        verify(accountRepository,never()).save(any());

    }
    @Test
    void createAccount_rejectNameWithNumbers (){

        var biscuit = new AccountDTO("Biscuit123",new BigDecimal(100));
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> accountService.addAccount(biscuit)
        );
        assertTrue(e.getMessage().toLowerCase().contains("name"));

        verify(accountRepository,never()).existsByNameIgnoreCase(anyString());
        verify(accountRepository,never()).save(any());

    }

    @Test
    void createAccount_decline_duplicate_name(){

        var orga = new AccountDTO("Orga",new BigDecimal(100));

        when(accountRepository.existsByNameIgnoreCase("Orga")).thenReturn(true);

        AccountNameAlreadyExistsException ex = assertThrows(
                AccountNameAlreadyExistsException.class,
                () -> accountService.addAccount(orga)
        );
       // assertTrue(ex.getMessage().toLowerCase().contains("exists"));
        assertEquals("Account name already exists: Orga", ex.getMessage());
        verify(accountRepository).existsByNameIgnoreCase("Orga");
        verify(accountRepository,never()).save(any());
    }

    @Test
    void getBalance_throws_exception_for_notfound_acc() {
        Integer id = 999;
        when(accountRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(AccountNotFoundException.class,
                () -> accountService.getBalanceById(id));

        verify(accountRepository).findById(id);
        verifyNoInteractions(accountMapper2);
    }
}


