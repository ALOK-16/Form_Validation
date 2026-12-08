package com.example.formvalidation.service;

import com.example.formvalidation.controller.UserController;
import com.example.formvalidation.entity.User;
import com.example.formvalidation.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService
{
    @Autowired
    UserRepo userRepo;

    public void saveUser(User user)
    {
        userRepo.save(user);
    }

}
