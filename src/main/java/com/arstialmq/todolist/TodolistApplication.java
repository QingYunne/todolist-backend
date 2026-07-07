package com.arstialmq.todolist;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.TimeZone;

@SpringBootApplication
@EnableJpaAuditing
public class TodolistApplication {

    public static void main(String[] args) {
//        System.out.println(TimeZone.getDefault());
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));

        System.out.println(TimeZone.getDefault().getID());

        System.out.println(TimeZone.getDefault().getID());
        SpringApplication.run(TodolistApplication.class, args);
    }

}
