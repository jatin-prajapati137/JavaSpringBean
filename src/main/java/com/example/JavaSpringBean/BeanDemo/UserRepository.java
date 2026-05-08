package com.example.JavaSpringBean.BeanDemo;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    public String getUser() {
        return "User From DataBase";
    }
}
