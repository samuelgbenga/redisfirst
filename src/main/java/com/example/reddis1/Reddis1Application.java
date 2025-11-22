package com.example.reddis1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Reddis1Application {

    public static void main(String[] args) {
        SpringApplication.run(Reddis1Application.class, args);
    }

}
