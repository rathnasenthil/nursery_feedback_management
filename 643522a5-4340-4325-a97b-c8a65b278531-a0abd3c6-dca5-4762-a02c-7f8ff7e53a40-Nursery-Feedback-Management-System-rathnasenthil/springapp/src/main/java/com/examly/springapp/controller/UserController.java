package com.examly.springapp.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping
    public ResponseEntity<User> saveUser(@RequestBody User user){
        User u = userService.saveUser(user);
        if(u!=null){
            return new ResponseEntity<>(u,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @GetMapping
    public ResponseEntity<List<User>> getAll(){
        List<User> users = userService.getAll();
        
            return new ResponseEntity<>(users,HttpStatus.OK);
        
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable long id){
        User u = userService.getUserById(id);
        if(u!=null){
            return new ResponseEntity<>(u,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable long id,@RequestBody User user){
        User updated = userService.updateUser(id, user);
        if(updated!=null){
            return new ResponseEntity<>(updated,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUserByRole(@PathVariable String role){
        List<User> users = userService.getUserByRole(role);
        if(!users.isEmpty()){
            return new ResponseEntity<>(users,HttpStatus.OK);
        }
        return new ResponseEntity<>("No users found with role: MANAGER", HttpStatus.NO_CONTENT);
    }
    @GetMapping("/username/{username}/role/{role}")
    public ResponseEntity<?> getUserByUsernameandRole(@PathVariable String username, @PathVariable String role){
        List<User> users = userService.getUserByUserNameandRole(username,role);
        if(!users.isEmpty()){
            return new ResponseEntity<>(users,HttpStatus.OK);
        }
        return new ResponseEntity<>("No users found with username: "+username, HttpStatus.NO_CONTENT);
    }
     





}
