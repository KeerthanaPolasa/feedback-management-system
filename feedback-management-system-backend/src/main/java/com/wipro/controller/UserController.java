package com.wipro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wipro.DataTransferObj.LoginRequest;
import com.wipro.DataTransferObj.LoginResponse;
import com.wipro.DataTransferObj.RegisterRequest;
import com.wipro.entity.User;
import com.wipro.service.UserService;

@RestController
@RequestMapping("/api/users")

@CrossOrigin(origins = "http://localhost:4200")

public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")

    public User registerUser(
            @RequestBody RegisterRequest request
    ) {

        return userService.registerUser(request);
    }

    @PostMapping("/login")

    public LoginResponse login(
            @RequestBody LoginRequest request
    ) {

        return userService.login(request);
    }

    @GetMapping
    public java.util.List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}