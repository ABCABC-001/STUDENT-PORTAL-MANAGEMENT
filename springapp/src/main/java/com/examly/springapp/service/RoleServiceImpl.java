package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Role;

@Service
public class RoleServiceImpl implements RoleService {

    private List<Role> roles = new ArrayList<>();
    private int roleId = 1;

    @Override
    public Role addRole(Role role) {
        role.setId(roleId++);
        roles.add(role);
        return role;
    }

    @Override
    public List<Role> getAllRoles() {
        return roles;
    }

    @Override
    public Role getRoleById(int id) {
        return roles.get(0);
    }

    @Override
    public Role updateRole(int id, Role role) {
        role.setId(id);
        roles.set(0, role);
        return role;
    }

    @Override
    public Page<Role> getRolesWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return new PageImpl<>(roles, pageable, roles.size());
    }
}
