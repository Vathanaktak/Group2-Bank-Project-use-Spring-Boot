package org.example.javabankproject.service.customer;
import org.example.javabankproject.dto.customer.CustomerRequest;
import org.example.javabankproject.dto.customer.CustomerResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public  interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest customerRequest);
    Boolean login(String username,String password);
    Page<CustomerResponse> getAllCustomer(Pageable pageable);
    CustomerResponse search(Long id);
    CustomerResponse delete(Long id);
    CustomerResponse update(Long id,CustomerRequest customerRequest);
    Integer updateBalance(String username,Double amount);
    Integer withdraw(String username,Double amount);
}
