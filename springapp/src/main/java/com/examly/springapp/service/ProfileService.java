package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Profile;

public interface ProfileService {

    Profile add(Profile p);

    List<Profile> getAll();

    Profile getById(int id);

    Profile update(int id, Profile p);

    List<Profile> getByName(String name);

    List<Profile> getByNameAndAddress(String name, String address);
}
