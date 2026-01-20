package com.nova;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.nova")
public class NovaOrderService1Application {
	
    public static void main(String[] args) {
        SpringApplication.run(NovaOrderService1Application.class, args);
    }
}

