package org.example.javabankproject.restController.transaction;

import lombok.RequiredArgsConstructor;
import org.example.javabankproject.dto.transaction.TransactionRequest;
import org.example.javabankproject.dto.transaction.TransactionResponse;
import org.example.javabankproject.service.customer.transaction.TransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionRestController {
    private final TransactionService transactionService;

    @PostMapping
    public TransactionResponse create(
            @RequestBody TransactionRequest request
            ){
        return transactionService.create(request);
    }
    @GetMapping
    public Page<TransactionResponse> getAll(Pageable pageable){
        return transactionService.getAll(pageable);
    }
}
