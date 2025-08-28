package com.example.springbootwithdb.service;

import com.example.springbootwithdb.configuration.ResourceNotFoundException;
import com.example.springbootwithdb.configuration.annotation.LogExecutionTime;
import com.example.springbootwithdb.entity.UserEntity;
import com.example.springbootwithdb.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public  class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @LogExecutionTime
    @Override
    public UserEntity getUserById(Long userId) {
        return userRepository.findById((userId)).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
    }

    @LogExecutionTime
    @Override
    public List<UserEntity> getAllUser() {
        return userRepository.findAll();
    }
}
