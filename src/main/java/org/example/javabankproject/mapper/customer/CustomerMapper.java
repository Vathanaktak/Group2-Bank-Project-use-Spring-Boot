package org.example.javabankproject.mapper.customer;


import org.example.javabankproject.dto.customer.CustomerRequest;
import org.example.javabankproject.dto.customer.CustomerResponse;
import org.example.javabankproject.entity.customer.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {CustomerMapper.class})
public interface CustomerMapper {
    CustomerResponse toCustomerResponse(Customer customer);
    Customer toCustomer(CustomerRequest customerRequest);
}
