package com.example.loldata;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication()
public class LolDataApplication {

    public static void main(String[] args) {

        SpringApplication.run(LolDataApplication.class, args);
    }

}
