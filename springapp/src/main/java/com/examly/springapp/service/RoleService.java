package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Role;

public interface RoleService {
    Role addRole(Role role);
    List<Role> getAllRoles();
    Role getRoleById(int id);
    Role updateRole(int id, Role role);
    Page<Role>getRolesWithPagination(int page,int size);
}
