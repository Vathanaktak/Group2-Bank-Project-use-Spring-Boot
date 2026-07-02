package org.example.javabankproject.repository.customer;

import org.example.javabankproject.entity.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {
    boolean existsByUsernameAndPassword(String username, String password);
}
