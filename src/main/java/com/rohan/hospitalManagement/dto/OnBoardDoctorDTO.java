package com.rohan.hospitalManagement.dto;

import lombok.Data;

@Data
public class OnBoardDoctorDTO {
    private Long id;
    private String name;
    private String email;
    private String specialization;
}
