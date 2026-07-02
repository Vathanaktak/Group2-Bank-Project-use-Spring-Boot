package org.example.javabankproject.restController.customer;

import lombok.RequiredArgsConstructor;
import org.example.javabankproject.dto.customer.CustomerRequest;
import org.example.javabankproject.dto.customer.CustomerResponse;
import org.example.javabankproject.service.customer.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/customers")
@RequiredArgsConstructor
public class CustomerRestController {
    private final CustomerService customerService;

    @PostMapping
    public CustomerResponse createCustomer(
            @RequestBody CustomerRequest customerRequest
            ){
        return customerService.createCustomer(customerRequest);
    }
    @GetMapping
    public Page<CustomerResponse> getAllCustomer(Pageable pageable){
        return customerService.getAllCustomer(pageable);
    }
    @GetMapping("/login")
    public Boolean login( @RequestParam(defaultValue = "") String username,
                          @RequestParam(defaultValue = "") String password){
        return customerService.login(username,password);
    }
}
