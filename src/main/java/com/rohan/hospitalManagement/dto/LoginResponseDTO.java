package com.rohan.hospitalManagement.dto;

import lombok.Data;

@Data
public class LoginResponseDTO {
    private String userId;
    private String jwt;
}
