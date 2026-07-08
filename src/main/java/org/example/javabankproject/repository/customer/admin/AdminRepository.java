package org.example.javabankproject.repository.customer.admin;

import org.example.javabankproject.entity.admin.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin,Long> {
    Boolean existsByUsernameAndPassword(String username,String password);
}
