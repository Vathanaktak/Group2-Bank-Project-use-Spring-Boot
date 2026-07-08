package org.example.javabankproject.restController.customer.admin;

import lombok.RequiredArgsConstructor;
import org.example.javabankproject.dto.admin.AdminRequest;
import org.example.javabankproject.entity.admin.Admin;
import org.example.javabankproject.service.customer.admin.AdminService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminRestController {
    private final AdminService adminService;
    @GetMapping("/login")
    public Boolean login(
            @RequestParam(defaultValue = "") String username,
            @RequestParam(defaultValue = "") String password
    ){
      return  adminService.login(username, password);
    }
    @PostMapping
    public Admin create(@RequestBody AdminRequest adminRequest){
        return adminService.create(adminRequest);
    }
}
