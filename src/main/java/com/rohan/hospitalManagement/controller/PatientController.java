package com.rohan.hospitalManagement.controller;

import com.rohan.hospitalManagement.dto.AppointmentDTO;
import com.rohan.hospitalManagement.dto.CreateAppointmentDTO;
import com.rohan.hospitalManagement.dto.PatientDTO;
import com.rohan.hospitalManagement.service.AppointmentService;
import com.rohan.hospitalManagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final AppointmentService appointmentService;

    @PostMapping("/appointment")
    public ResponseEntity<AppointmentDTO> addAppointment(@RequestBody CreateAppointmentDTO createAppointmentDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createAppointment(createAppointmentDTO));
    }

    @GetMapping("/appointment/{id}")
    public ResponseEntity<List<AppointmentDTO>> getAllAppointments(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.getAllAppointmentsByPatient(id));
    }

    @GetMapping("/profile/{id}")
    public ResponseEntity<PatientDTO> getPatient(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(patientService.getPatientById(id));
    }
}
