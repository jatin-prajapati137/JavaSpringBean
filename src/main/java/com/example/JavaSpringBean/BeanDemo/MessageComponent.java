package com.example.JavaSpringBean.BeanDemo;

import org.springframework.stereotype.Component;

@Component
public class MessageComponent {

    public String getMessage() {
       for (int i=0;  i<10; i++){
           System.out.println("User message");
       }
       return "Bean Execute Successfully";
    }
}
