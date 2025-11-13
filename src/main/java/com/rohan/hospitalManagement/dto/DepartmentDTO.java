package com.rohan.hospitalManagement.dto;

import lombok.Data;

import java.util.Set;

@Data
public class DepartmentDTO {
    Long id;
    String name;
    DoctorDTO doctor;
    Set<DoctorDTO> doctors;
}