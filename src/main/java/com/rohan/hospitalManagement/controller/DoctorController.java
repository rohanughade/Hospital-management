package com.rohan.hospitalManagement.controller;

import com.rohan.hospitalManagement.dto.AppointmentDTO;
import com.rohan.hospitalManagement.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/doctor")
@RequiredArgsConstructor
public class DoctorController {
    private final AppointmentService appointmentService;

    @GetMapping("/appointment/{id}")
    public ResponseEntity<List<AppointmentDTO>> getAppointment(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.getAllAppointmentsByDoctor(id));
    }

}
