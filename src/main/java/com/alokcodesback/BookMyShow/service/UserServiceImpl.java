package com.alokcodesback.BookMyShow.service;

import com.alokcodesback.BookMyShow.entities.User;
import com.alokcodesback.BookMyShow.repositories.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl {

    @Autowired
    private UsersRepository usersRepository;


    public List<User> createMultipleUsers(List<User> users) {
        return this.usersRepository.saveAll(users);
    }
}
