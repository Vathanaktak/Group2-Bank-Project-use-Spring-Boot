package org.example.javabankproject.service.customer;

import lombok.RequiredArgsConstructor;
import org.example.javabankproject.dto.customer.CustomerRequest;
import org.example.javabankproject.dto.customer.CustomerResponse;
import org.example.javabankproject.mapper.customer.CustomerMapper;
import org.example.javabankproject.repository.customer.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private  final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    @Override
    public CustomerResponse createCustomer(CustomerRequest customerRequest) {
        var customer = customerMapper.toCustomer(customerRequest);
        return customerMapper.toCustomerResponse(customerRepository.save(customer));
    }

    @Override
    public Boolean login(String username, String password) {
        return customerRepository.existsByUsernameAndPassword(
                username, password);
    }

    @Override
    public Page<CustomerResponse> getAllCustomer(Pageable pageable) {
        return customerRepository.findAll(pageable)
                .map(customerMapper::toCustomerResponse);
    }

    @Override
    public CustomerResponse search(Long id) {
        var customer = customerRepository.findById(id)
                .orElseThrow(()
                -> new NoSuchElementException("Not Found")
                );
        return customerMapper.toCustomerResponse(customer);
    }

    @Override
    public CustomerResponse delete(Long id) {
        var customer = customerRepository.findById(id)
                .orElseThrow(
                        () -> new NoSuchElementException("Customer Not found")
                );
        return customerMapper.toCustomerResponse(customer);
    }

    @Override
    public CustomerResponse update(Long id, CustomerRequest request) {

        var customer = customerRepository.findById(id)
                .orElseThrow(
                        () -> new NoSuchElementException("Customer Not Found")
                );

        if(request.email() != null){
            customer.setBalance(request.balance());
        }
        if(request.username() != null) {
            customer.setUsername(request.username());
        }
        if(request.password() != null){
            customer.setPassword(request.password());
        }
        return customerMapper.toCustomerResponse(customerRepository.save(customer));
    }

    @Override
    public Integer updateBalance(String username, Double amount) {
        return customerRepository.updateBalance(username,amount);
    }

    @Override
    public Integer withdraw(String username, Double amount) {
        var customer = customerRepository.findByUsername(username);
        if(customer == null){
            return 0;
        }
        if(customer.getBalance() < amount){
            return 0;
        }
        return customerRepository.withdraw(username,amount);
    }

}
