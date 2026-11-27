package ru.sorm_data_loader_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SORMDataLoaderApplication {
    public static void main(String[] args) {
        SpringApplication.run(SORMDataLoaderApplication.class, args);
    }
}