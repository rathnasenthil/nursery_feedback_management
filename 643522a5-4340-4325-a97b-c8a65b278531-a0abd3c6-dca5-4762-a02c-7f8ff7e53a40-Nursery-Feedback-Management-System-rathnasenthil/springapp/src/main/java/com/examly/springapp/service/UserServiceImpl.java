package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.repository.UserRepo;
import com.examly.springapp.model.User;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserRepo userRepo;

    @Override
    public User saveUser(User user) {
        return userRepo.save(user);
    }

    @Override
    public List<User> getAll() {
        return userRepo.findAll();
    }

    @Override
    public User getUserById(long userId) {
        return userRepo.findById(userId).orElse(null);
    }

    @Override
    public User updateUser(long id, User user) {
        Optional<User> existing = userRepo.findById(id);
        if(existing.isPresent()){
            User u = existing.get();
            u.setUsername(user.getUsername());
            u.setEmail(user.getEmail());
            u.setRole(user.getRole());
            return userRepo.save(u);
        }
        return null;
    }

    @Override
    public List<User> getUserByRole(String role) {
        return userRepo.findUserByRole(role);
    }

    @Override
    public List<User> getUserByUserNameandRole(String username, String role) {
        return userRepo.findByUsernameAndRole(username, role);
    }
    
}
