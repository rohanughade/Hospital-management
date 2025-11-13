package com.rohan.hospitalManagement.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateAppointmentDTO {
    private Long doctorId;
    private Long patientId;
    private String reason;
    private LocalDateTime appointmentTime;
}
