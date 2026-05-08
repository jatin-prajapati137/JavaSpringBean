package com.example.JavaSpringBean.BeanDemo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public String  appName() {
        return "spring bean example";
    }
}
