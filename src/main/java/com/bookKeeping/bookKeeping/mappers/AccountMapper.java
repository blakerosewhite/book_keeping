package com.bookKeeping.bookKeeping.mappers;


import com.bookKeeping.bookKeeping.dto.AccountDTO;
import com.bookKeeping.bookKeeping.dto.ResponseAccountDTO;
import com.bookKeeping.bookKeeping.model.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(target = "name", source = "name")
    @Mapping(target = "balance", source = "balance")
    Account toAccount(AccountDTO dto);


    @Mapping(target = "account_id", source = "account_id")
    ResponseAccountDTO toResponseAccount(Account dto);

}
