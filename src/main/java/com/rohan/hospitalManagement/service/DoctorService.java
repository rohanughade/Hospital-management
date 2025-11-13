package com.rohan.hospitalManagement.service;

import com.rohan.hospitalManagement.dto.DepartmentDTO;
import com.rohan.hospitalManagement.dto.DoctorDTO;
import com.rohan.hospitalManagement.entity.Doctor;
import com.rohan.hospitalManagement.dto.OnBoardDoctorDTO;
import com.rohan.hospitalManagement.repository.DoctorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public List<DoctorDTO> getAllDoctors(){
        return doctorRepository.findAll().stream().map((element) -> modelMapper.map(element, DoctorDTO.class)).toList();
    }

    @Transactional
    public DoctorDTO getDoctorById(Long id){
        Doctor doctor = doctorRepository.findById(id).orElseThrow();
        return modelMapper.map(doctor, DoctorDTO.class);
    }

    @Transactional
    public DoctorDTO addDoctor(OnBoardDoctorDTO onBoardDoctorDTO){
        if (doctorRepository.existsById(onBoardDoctorDTO.getId())){
            throw new IllegalStateException("Doctor already exists");
        }
        Doctor doctor = Doctor.builder()
                .name(onBoardDoctorDTO.getName())
                .email(onBoardDoctorDTO.getEmail())
                .specialization(onBoardDoctorDTO.getSpecialization())
                .build();
        return modelMapper.map(doctorRepository.save(doctor), DoctorDTO.class);

    }

    @Transactional
    public List<DepartmentDTO>  getAllDepartments(Long doctorId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        return doctor.getDepartments().stream().map((element) -> modelMapper.map(element, DepartmentDTO.class)).toList();
    }
}
