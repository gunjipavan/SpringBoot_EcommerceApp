package com.grabdeal.application.dto;

import lombok.Data;

@Data
public class UserRequest {

    private String name;
    private String phone;
    private String emailID;
    private AddressDTO address;
}
