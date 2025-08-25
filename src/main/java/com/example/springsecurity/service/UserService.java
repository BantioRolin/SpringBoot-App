package com.example.springsecurity.service;

import com.example.springsecurity.entity.User;
import com.example.springsecurity.model.LoginData;

public interface UserService {
    public User register(User user);
    public String login(LoginData loginData);

}
