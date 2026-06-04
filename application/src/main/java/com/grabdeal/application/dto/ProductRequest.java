package com.grabdeal.application.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {

    private String name;
    private String description;
    private Integer quantity;
    private BigDecimal price;
    private String category;
    private String imageURL;


}
