package com.grabdeal.application.dto;

import lombok.Data;

@Data
public class UserResponse {
    private String id;
    private String name;
    private String phone;
    private String emailID;
    private String role;
    private AddressDTO address;
    private String createdDTM;
    private String updatedDTM;
}
