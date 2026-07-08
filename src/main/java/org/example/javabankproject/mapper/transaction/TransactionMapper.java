package org.example.javabankproject.mapper.transaction;

import org.example.javabankproject.dto.transaction.TransactionRequest;
import org.example.javabankproject.dto.transaction.TransactionResponse;
import org.example.javabankproject.entity.transaction.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {TransactionMapper.class})
public interface TransactionMapper {

    Transaction ToTransaction(TransactionRequest transactionRequest);
    TransactionResponse toResponse(Transaction transaction);

}
