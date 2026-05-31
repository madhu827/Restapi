package com.example.RestApi.Controller;

import com.example.RestApi.Service.UserService;
import com.example.RestApi.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService service;
    @PutMapping("/register")
    public void register(@RequestBody User user){
        service.register(user);
    }
    @PutMapping("/login")
    public String login(@RequestBody User user){
      return  service.verify(user);
    }

}
