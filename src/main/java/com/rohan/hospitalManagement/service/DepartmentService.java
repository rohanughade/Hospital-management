package com.rohan.hospitalManagement.service;

import com.rohan.hospitalManagement.dto.DepartmentDTO;
import com.rohan.hospitalManagement.dto.DoctorDTO;
import com.rohan.hospitalManagement.entity.Department;
import com.rohan.hospitalManagement.entity.Doctor;
import com.rohan.hospitalManagement.repository.DepartmentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public DepartmentDTO getDepartmentById(Long id){
        Department department = departmentRepository.findById(id).orElseThrow();
        return modelMapper.map(department, DepartmentDTO.class);
    }

    @Transactional
    public List<DepartmentDTO> getAllDepartments(){
        return departmentRepository.findAll().stream().map((element) -> modelMapper.map(element, DepartmentDTO.class)).collect(Collectors.toList());
    }

    @Transactional
    public DoctorDTO getDepartmentHead(Long departmentId){
        Department department = departmentRepository.findById(departmentId).orElseThrow();
        Doctor doctor = department.getDoctor();
        return modelMapper.map(doctor, DoctorDTO.class);
    }

    @Transactional
    public List<DoctorDTO> getAllDoctorsByDepartment(Long departmentId){
        Department department = departmentRepository.findById(departmentId).orElseThrow();
        return department.getDoctors().stream().map((element) -> modelMapper.map(element, DoctorDTO.class)).toList();
    }

}
