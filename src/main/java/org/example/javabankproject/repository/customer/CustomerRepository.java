package org.example.javabankproject.repository.customer;

import jakarta.transaction.Transactional;
import org.example.javabankproject.entity.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {
    boolean existsByUsernameAndPassword(String username, String password);
    Customer findByUsername(String username);
    //Update Balance using query
    @Modifying
    @Transactional
    @Query("UPDATE customer_tbl c set c.balance = c.balance + :bal where c.username = :username")
    Integer updateBalance(@Param("username") String username, @Param("bal") Double bal);

    @Modifying
    @Transactional
    @Query("UPDATE customer_tbl c set c.balance = c.balance - :bal where c.username = :username")
    Integer withdraw(@Param("username") String username, @Param("bal") Double bal);
}
