package com.test.task.springbootprct;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories
public class SpringBootPrctApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootPrctApplication.class, args);
    }

}
