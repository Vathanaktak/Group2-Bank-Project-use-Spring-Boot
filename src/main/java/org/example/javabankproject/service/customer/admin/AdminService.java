package org.example.javabankproject.service.customer.admin;

import org.example.javabankproject.dto.admin.AdminRequest;
import org.example.javabankproject.entity.admin.Admin;
import org.springframework.stereotype.Service;


public interface AdminService {
    Admin create(AdminRequest adminRequest);
    Boolean login(String username,String password);
}
