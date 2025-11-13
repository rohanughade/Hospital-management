package com.rohan.hospitalManagement.dto;

import com.rohan.hospitalManagement.entity.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupCountResponse {
    private BloodGroupType bloodGroup;
    private Long count;

}
