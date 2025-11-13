package com.rohan.hospitalManagement.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AppointmentDTO {
    private Long id;
    private LocalDateTime appointmentTime;
    private String reason;
    private DoctorDTO doctorDTO;
    private PatientDTO patientDTO;
}
