package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingService service;

    @PostMapping
    public ResponseEntity<UserRoleMapping> add(@RequestBody UserRoleMapping m) {
        return new ResponseEntity<>(service.addMapping(m), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAll() {
        return new ResponseEntity<>(service.getAllMappings(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getById(@PathVariable int id) {
        return new ResponseEntity<>(service.getById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> update(
            @PathVariable int id,
            @RequestBody UserRoleMapping m) {
        return new ResponseEntity<>(service.updateMapping(id, m), HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUserId(
            @PathVariable int userId) {

        List<UserRoleMapping> list = service.getByUserId(userId);

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

   
    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getByUserIdAndRoleId(
            @PathVariable int userId,
            @PathVariable int roleId) {

        UserRoleMapping m = service.getByUserIdAndRoleId(userId, roleId);

        if (m == null) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(m, HttpStatus.OK);
    }
}
