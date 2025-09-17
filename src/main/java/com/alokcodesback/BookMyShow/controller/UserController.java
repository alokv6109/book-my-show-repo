package com.alokcodesback.BookMyShow.controller;

import com.alokcodesback.BookMyShow.entities.User;
import com.alokcodesback.BookMyShow.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @Autowired
    private UserServiceImpl userService;

    @PostMapping("/")
    public ResponseEntity<List<User>> createMultipleUsersRequest(@RequestBody List<User> users){
        List<User> users1 = this.userService.createMultipleUsers(users);
        return new ResponseEntity<>(users1, HttpStatus.CREATED);
    }

}
