package com.silkandshine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class SilkAndShineApplication {

    public static void main(String[] args) {
        SpringApplication.run(SilkAndShineApplication.class, args);
    }
}
