package org.example.javabankproject.service.customer.admin;

import lombok.RequiredArgsConstructor;
import org.example.javabankproject.dto.admin.AdminRequest;
import org.example.javabankproject.entity.admin.Admin;
import org.example.javabankproject.mapper.admin.AdminMapper;
import org.example.javabankproject.repository.customer.admin.AdminRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService{
    private final AdminRepository adminRepository;
    private final AdminMapper adminMapper;

    @Override
    public Admin create(AdminRequest adminRequest) {
        var admin = adminMapper.toAdmin(adminRequest);
        return adminRepository.save(admin);
    }

    @Override
    public Boolean login(String username, String password) {
        return adminRepository.existsByUsernameAndPassword(username, password);
    }
}
