package com.example.formvalidation.controller;

import com.example.formvalidation.entity.User;
import com.example.formvalidation.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController
{
    @Autowired
    UserService userService;
    @PostMapping("/user-form")
    public void userForm(@Valid @RequestBody User user)
    {
        userService.saveUser(user);
    }

}
