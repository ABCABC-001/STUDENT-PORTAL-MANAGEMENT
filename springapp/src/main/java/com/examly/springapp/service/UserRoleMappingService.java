package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.UserRoleMapping;

public interface UserRoleMappingService {

    UserRoleMapping addMapping(UserRoleMapping mapping);

    List<UserRoleMapping> getAllMappings();

    UserRoleMapping getById(int id);

    UserRoleMapping updateMapping(int id, UserRoleMapping mapping);

    List<UserRoleMapping> getByUserId(int userId);

    UserRoleMapping getByUserIdAndRoleId(int userId, int roleId);
}
