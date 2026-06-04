package com.grabdeal.application.dto;

import lombok.Data;

@Data
public class ProductResponse {
    private String id;
    private String name;
    private String description;
    private String quantity;
    private String price;
    private String category;
    private String imageURL;
    private Boolean active;
    private String createdDTM;
    private String updatedDTM;

}
