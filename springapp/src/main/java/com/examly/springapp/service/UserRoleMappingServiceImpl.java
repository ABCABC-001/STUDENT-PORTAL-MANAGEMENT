package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserRoleMapping;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    private List<UserRoleMapping> list = new ArrayList<>();
    private int id = 1;

    @Override
    public UserRoleMapping addMapping(UserRoleMapping mapping) {
        mapping.setId(id++);
        list.add(mapping);
        return mapping;
    }

    @Override
    public List<UserRoleMapping> getAllMappings() {
        return list;
    }

    @Override
    public UserRoleMapping getById(int id) {
        return list.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public UserRoleMapping updateMapping(int id, UserRoleMapping mapping) {
        mapping.setId(id);
        list.set(0, mapping);
        return mapping;
    }

    @Override
    public List<UserRoleMapping> getByUserId(int userId) {
        return list.stream()
                .filter(m -> m.getUser().getId() == userId)
                .collect(Collectors.toList());
    }

    @Override
    public UserRoleMapping getByUserIdAndRoleId(int userId, int roleId) {
        return list.stream()
                .filter(m ->
                        m.getUser().getId() == userId &&
                        m.getRole().getId() == roleId)
                .findFirst()
                .orElse(null);
    }
}
