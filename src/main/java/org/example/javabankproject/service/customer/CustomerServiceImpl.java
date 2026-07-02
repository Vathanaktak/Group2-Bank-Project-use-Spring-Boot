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
}
