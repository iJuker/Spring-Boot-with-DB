package com.example.springbootwithdb.controller;


import com.example.springbootwithdb.configuration.ApiResponse;
import com.example.springbootwithdb.entity.UserEntity;
import com.example.springbootwithdb.service.UserServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserServiceImpl userService;

    public UserController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ApiResponse<UserEntity> getUserById(@PathVariable Long id) {
        return new ApiResponse<>(HttpStatus.OK.value(), userService.getUserById(id), "Success");
    }
//
//    @GetMapping
//    public List<UserEntity> getAllUsers() {
//        return userService.getAllUsers();
//    }
//
//    @PostMapping("/create-user")
//    public  UserEntity createUser(@RequestBody UserEntity user){
//        return userService.createUser(user);
//    }
//
//    @PutMapping("/update-user/{id}")
//    public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity user ){
//        return userService.updateUser(id,user);
//    }
//
//    @DeleteMapping("/delete-user/{id}")
//    public void deleteUser(@PathVariable Long id){
//        userService.deleteUser(id);
//    }
}
