package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.UserAccount;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    private UserAccount stored;

    @Override
    public UserAccount createUser(UserAccount user) {
        user.setId(1);
        stored = user;
        return user;
    }
}
