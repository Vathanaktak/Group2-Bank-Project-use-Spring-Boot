package org.example.javabankproject.service.customer.transaction;

import jakarta.transaction.Transactional;
import org.example.javabankproject.dto.transaction.TransactionRequest;
import org.example.javabankproject.dto.transaction.TransactionResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface TransactionService {
    TransactionResponse create(TransactionRequest request);
    Page<TransactionResponse> getAll(Pageable pageable);
}
