package com.example.userManagement.service;

import com.example.userManagement.dto.UserRequestDto;
import com.example.userManagement.model.User;
import com.example.userManagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void addUser(UserRequestDto dto) {
        User user = new User(dto.getId(), dto.getName());
        userRepository.save(user);
    }

}
