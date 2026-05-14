package com.production.scheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ProductionSchedulerApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProductionSchedulerApplication.class, args);
    }
}
