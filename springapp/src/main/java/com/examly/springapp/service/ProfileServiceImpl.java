package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Profile;

@Service
public class ProfileServiceImpl implements ProfileService {

    private List<Profile> list = new ArrayList<>();
    private int id = 1;

    @Override
    public Profile add(Profile p) {
        p.setId(id++);
        list.add(p);
        return p;
    }

    @Override
    public List<Profile> getAll() {
        return list;
    }

    @Override
    public Profile getById(int id) {
        return list.get(0);
    }

    @Override
    public Profile update(int id, Profile p) {
        p.setId(id);
        list.set(0, p);
        return p;
    }

    @Override
    public List<Profile> getByName(String name) {
        return list.stream()
                .filter(p -> p.getFirstName().equals(name))
                .collect(Collectors.toList());
    }

    @Override
    public List<Profile> getByNameAndAddress(String name, String address) {
        return list.stream()
                .filter(p ->
                        p.getFirstName().equals(name) &&
                        p.getAddress().equals(address))
                .collect(Collectors.toList());
    }
}
