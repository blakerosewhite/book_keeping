package com.bookKeeping.bookKeeping.integration;


import com.bookKeeping.bookKeeping.dto.AccountDTO;
import com.bookKeeping.bookKeeping.dto.ResponseAccountDTO;
import com.bookKeeping.bookKeeping.dto.ResponseTransactionDTO;
import com.bookKeeping.bookKeeping.dto.TransactionDTO;
import com.bookKeeping.bookKeeping.model.Account;
import com.bookKeeping.bookKeeping.repository.AccountRepository;
import com.bookKeeping.bookKeeping.repository.TransactionRepository;
import com.bookKeeping.bookKeeping.service.AccountService;
import com.bookKeeping.bookKeeping.service.TransactionService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.transaction.support.TransactionTemplate;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
@Testcontainers
@SpringBootTest
public class TransactionServiceTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("book_keeping")
            .withUsername("admin")
            .withPassword("postgres");

    @DynamicPropertySource
    static void datasourceProps(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);

        // For tests: let Hibernate create/drop schema
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "create-drop");

        // optional: helps avoid "could not determine dialect" in some setups
        registry.add("spring.jpa.properties.hibernate.dialect",
                () -> "org.hibernate.dialect.PostgreSQLDialect");
    }

    @Autowired
    AccountRepository accountRepository;
   @Autowired
    AccountService accountService;
    @Autowired
    TransactionRepository transactionRepository;
    @Autowired
    TransactionService transactionService;

    @Test
    @Transactional
    void transfer_money() {
        ResponseAccountDTO lala = accountService.addAccount(new AccountDTO("Lala",new BigDecimal(4000)));
        ResponseAccountDTO setsuna = accountService.addAccount(new AccountDTO("Setsuna",new BigDecimal(4000)));

        ResponseTransactionDTO transferId = transactionService.transferMoney(new TransactionDTO(lala.account_id(),setsuna.account_id(),new BigDecimal(1000)));


        Account a1 = accountRepository.findByAccountId(lala.account_id()).orElseThrow();
        Account a2 = accountRepository.findByAccountId(setsuna.account_id()).orElseThrow();

        assertThat(a1.getBalance()).isEqualByComparingTo(new BigDecimal(3000));
        assertThat(a2.getBalance()).isEqualByComparingTo(new BigDecimal(5000));


        assertThat(transactionRepository.findById(transferId.transaction_id())).isPresent();

    }
@Autowired
    TransactionTemplate tx;

   @Test

    void two_transaction_run () throws  Exception{

       ResponseAccountDTO mikazuki =
               tx.execute(status -> accountService.addAccount(new AccountDTO("Mikazuki", new BigDecimal(1000))));
       ResponseAccountDTO orga =
               tx.execute(status -> accountService.addAccount(new AccountDTO("Orga", new BigDecimal(0))));
       ResponseAccountDTO biscuit =
               tx.execute(status -> accountService.addAccount(new AccountDTO("Biscuit", new BigDecimal(0))));



       ExecutorService pool = Executors.newFixedThreadPool(2);


       //Start process the same time
       CountDownLatch ready = new CountDownLatch(2);
       CountDownLatch start = new CountDownLatch(1);

       AtomicInteger success = new AtomicInteger(0);
       AtomicInteger failed = new AtomicInteger(0);
       ConcurrentLinkedQueue<Throwable> errors = new ConcurrentLinkedQueue<>();
       Callable<Void> t1 = () -> {
           ready.countDown();
           start.await();
           try {
               transactionService.transferMoney(new TransactionDTO(mikazuki.account_id(), orga.account_id(), new BigDecimal(700)));
               success.incrementAndGet();
           } catch (Throwable ex) {
               errors.add(ex);
               failed.incrementAndGet();
           }
           return null;
       };

       Callable<Void> t2 = () -> {
           ready.countDown();
           start.await();
           try {
               transactionService.transferMoney(new TransactionDTO(mikazuki.account_id(), biscuit.account_id(), new BigDecimal(700)));
               success.incrementAndGet();
           } catch (Throwable ex) {
               errors.add(ex);
               failed.incrementAndGet();
           }
           return null;
       };
       Future<Void> f1 = pool.submit(t1);
       Future<Void> f2 = pool.submit(t2);


       assertThat(ready.await(5, TimeUnit.SECONDS)).isTrue();
       start.countDown();

       f1.get(10, TimeUnit.SECONDS);
       f2.get(10, TimeUnit.SECONDS);
       pool.shutdown();




       assertThat(success.get()).isEqualTo(1);
       assertThat(failed.get()).isEqualTo(1);



       Account mikazukiBal = accountRepository.findById(mikazuki.account_id()).orElseThrow();
       Account orgaBal = accountRepository.findById(orga.account_id()).orElseThrow();
       Account biscuitBal = accountRepository.findById(biscuit.account_id()).orElseThrow();



       assertThat(mikazukiBal.getBalance())
               .isIn(new BigDecimal("300.00"), new BigDecimal("1000"));


       BigDecimal sevenHundred = new BigDecimal("700");

       int received =
               (orgaBal.getBalance().compareTo(sevenHundred) == 0 ? 1 : 0) +
                       (biscuitBal.getBalance().compareTo(sevenHundred) == 0 ? 1 : 0);

       assertThat(received).isEqualTo(1);

       assertThat(transactionRepository.count()).isEqualTo(1);

   }

}
