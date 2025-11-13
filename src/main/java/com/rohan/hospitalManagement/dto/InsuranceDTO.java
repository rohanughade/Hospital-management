package com.rohan.hospitalManagement.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class InsuranceDTO {
    private Long id;
    private String policyNumber;
    private String provider;
    private LocalDate validUntil;
}
