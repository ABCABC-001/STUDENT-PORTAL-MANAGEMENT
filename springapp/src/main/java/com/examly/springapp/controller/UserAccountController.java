package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.UserAccount;

@RestController
@RequestMapping("/api/users")
public class UserAccountController {

    private List<UserAccount> users = new ArrayList<>();
    private int id = 1;

    @PostMapping
    public UserAccount createUser(@RequestBody UserAccount user) {
        user.setId(id++);
        users.add(user);
        return user;
    }
}
