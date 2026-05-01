package com.example.productbff;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ProductBffApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductBffApplication.class, args);
    }

}
