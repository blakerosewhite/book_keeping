package com.bookKeeping.bookKeeping.mappers;

import com.bookKeeping.bookKeeping.dto.ResponseTransactionDTO;
import com.bookKeeping.bookKeeping.dto.TransactionDTO;
import com.bookKeeping.bookKeeping.model.Account;
import com.bookKeeping.bookKeeping.model.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mapping(target = "fromAccount.account_id", source = "from_account_id")
    @Mapping(target = "toAccount.account_id", source = "to_account_id")
    @Mapping(target = "amount", source = "amount")
    Transaction toTransaction(TransactionDTO dto);


    @Mapping(target = "transfer_date", source = "transferDate")
    @Mapping(target = "from_account_id", source = "fromAccount.account_id")
    @Mapping(target = "to_account_id", source = "toAccount.account_id")
    @Mapping(target = "transaction_id", source = "transaction_id")
    ResponseTransactionDTO toResponseTransaction(Transaction dto);


}
