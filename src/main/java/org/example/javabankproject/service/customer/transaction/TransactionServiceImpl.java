package org.example.javabankproject.service.customer.transaction;

import lombok.RequiredArgsConstructor;
import org.example.javabankproject.dto.transaction.TransactionRequest;
import org.example.javabankproject.dto.transaction.TransactionResponse;
import org.example.javabankproject.mapper.transaction.TransactionMapper;
import org.example.javabankproject.repository.customer.transaction.TransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService{
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    @Override
    public TransactionResponse create(TransactionRequest request) {
        var transaction = transactionMapper.ToTransaction(request);
        transactionRepository.save(transaction);
        return transactionMapper.toResponse(transaction);
    }

    @Override
    public Page<TransactionResponse> getAll(Pageable pageable) {
        return transactionRepository.findAll(pageable)
                .map(transactionMapper::toResponse);
    }
}
