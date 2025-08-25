package com.example.springsecurity.controller;

import com.example.springsecurity.entity.User;
import com.example.springsecurity.model.LoginData;
import com.example.springsecurity.service.UserService;
import com.example.springsecurity.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        return  userService.register(user);
    }


    @PostMapping("/login")
    public String login(@RequestBody LoginData loginData) {
        return userService.login(loginData);




    }

}
