package com.example.oms.controller;

import com.example.oms.model.User;
import com.example.oms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("Login")
public class UserController {

    public UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/Login")
    public ResponseEntity<String> login(@RequestBody User user){
        userService.authenticate(user.getUserName(), user.getPassword());
        return ResponseEntity.ok("Login Success");
    }


}
