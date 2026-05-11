package com.example.userManagement.controller;

import com.example.userManagement.dto.UserRequestDto;
import com.example.userManagement.model.User;
import com.example.userManagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    public String addUser(@Valid @RequestBody UserRequestDto dto) {
        userService.addUser(dto);
        return "User Added Successfully";
    }
}
