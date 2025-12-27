package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.User;

public interface UserService {
    User saveUser(User user);
    List<User> getAll();
    User getUserById(long id);
    User updateUser(long id, User user);

    List<User> getUserByRole(String role);
    List<User> getUserByUserNameandRole(String username, String role);
    

}
