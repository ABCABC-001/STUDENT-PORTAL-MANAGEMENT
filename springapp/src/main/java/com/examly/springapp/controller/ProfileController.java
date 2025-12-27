package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Profile;
import com.examly.springapp.service.ProfileService;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    @Autowired
    private ProfileService service;

    @PostMapping
    public ResponseEntity<Profile> add(@RequestBody Profile p) {
        return new ResponseEntity<>(service.add(p), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Profile>> getAll() {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profile> getById(@PathVariable int id) {
        return new ResponseEntity<>(service.getById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profile> update(
            @PathVariable int id,
            @RequestBody Profile p) {
        return new ResponseEntity<>(service.update(id, p), HttpStatus.OK);
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Profile>> getByName(@PathVariable String name) {
        return new ResponseEntity<>(service.getByName(name), HttpStatus.OK);
    }

    
    @GetMapping("/search/{name}/{address}")
    public ResponseEntity<List<Profile>> getByNameAndAddress(
            @PathVariable String name,
            @PathVariable String address) {
        return new ResponseEntity<>(
                service.getByNameAndAddress(name, address),
                HttpStatus.OK);
    }
}
