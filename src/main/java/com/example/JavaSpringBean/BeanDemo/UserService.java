package com.example.JavaSpringBean.BeanDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String getUserService() {
        return userRepository.getUser();
    }
}
