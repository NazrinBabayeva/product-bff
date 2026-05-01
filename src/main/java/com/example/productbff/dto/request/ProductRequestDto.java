package com.example.productbff.dto.request;

import lombok.Data;

@Data
public class ProductRequestDto {
    private String name;
    private String description;
    private Double price;
    private Long quantity;
}
