package com.example.springbootwithdb.service;

import com.example.springbootwithdb.entity.UserEntity;

import java.util.List;
import java.util.Optional;

public interface UserService {

    UserEntity getUserById(Long userId);
    List<UserEntity> getAllUser();

}
