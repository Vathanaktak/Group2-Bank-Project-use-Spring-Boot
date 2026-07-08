package org.example.javabankproject.mapper.admin;

import org.example.javabankproject.dto.admin.AdminRequest;
import org.example.javabankproject.entity.admin.Admin;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {AdminMapper.class})
public interface AdminMapper {
    public Admin toAdmin(AdminRequest adminRequest);
}
