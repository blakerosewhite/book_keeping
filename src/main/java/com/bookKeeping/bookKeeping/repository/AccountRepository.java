package com.bookKeeping.bookKeeping.repository;

import com.bookKeeping.bookKeeping.model.Account;
import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository  extends JpaRepository<Account,Integer>, JpaSpecificationExecutor<Account> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @QueryHints({
            @QueryHint(name = "jakarta.persistence.lock.timeout", value = "2000")
    })
     @Query("SELECT a FROM Account a WHERE a.account_id = :id")
    Optional<Account> findByAccountId(@Param("id") Integer id);


    boolean existsByNameIgnoreCase(String name);


}
