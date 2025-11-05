package com.yorbisapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.yorbisapp")
public class YorbisApplication {
    public static void main(String[] args) {
        SpringApplication.run(YorbisApplication.class, args);
    }
}
