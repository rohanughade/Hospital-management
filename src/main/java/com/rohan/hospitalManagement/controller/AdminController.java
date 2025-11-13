package com.rohan.hospitalManagement.controller;

import com.rohan.hospitalManagement.dto.DoctorDTO;
import com.rohan.hospitalManagement.dto.OnBoardDoctorDTO;
import com.rohan.hospitalManagement.dto.PatientDTO;
import com.rohan.hospitalManagement.entity.Patient;
import com.rohan.hospitalManagement.service.DoctorService;
import com.rohan.hospitalManagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final DoctorService doctorService;
    private final PatientService patientService;

    @GetMapping("/patient")
    public ResponseEntity<List<PatientDTO>> getAllPatients( @RequestParam(value = "page",defaultValue = "0") int pageNo,
                                                            @RequestParam(value = "size",defaultValue = "10") int pageSize
    ){
        return ResponseEntity.ok(patientService.getAllPatients(pageNo,pageSize));
    }

    @PostMapping("/doctor")
    public ResponseEntity<DoctorDTO> post(@RequestBody OnBoardDoctorDTO onBoardDoctorDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.addDoctor(onBoardDoctorDTO));
    }
}
