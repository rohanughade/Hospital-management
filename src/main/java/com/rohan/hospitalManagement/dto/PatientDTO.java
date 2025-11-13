package com.rohan.hospitalManagement.dto;

import com.rohan.hospitalManagement.entity.type.BloodGroupType;
import lombok.Data;
import java.time.LocalDate;

@Data
public class PatientDTO {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private String email;
    private BloodGroupType bloodGroup;
    private String gender;
}
