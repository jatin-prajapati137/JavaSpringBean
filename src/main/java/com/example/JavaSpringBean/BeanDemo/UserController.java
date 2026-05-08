package com.example.JavaSpringBean.BeanDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private MessageComponent messageComponent;

    @GetMapping("/user")
    public String getUser(){
        return userService.getUserService();
    }

    @GetMapping("/message")
    public String getMessage(){
        return messageComponent.getMessage();
    }
}
