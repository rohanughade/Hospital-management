package com.rohan.hospitalManagement.service;

import com.rohan.hospitalManagement.dto.PatientDTO;
import com.rohan.hospitalManagement.entity.Patient;
import com.rohan.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public PatientDTO getPatientById(Long id){
        Patient patient = patientRepository.findById(id).orElseThrow(()->new IllegalArgumentException("patient not found"));
        return modelMapper.map(patient,PatientDTO.class) ;
    }

    public List<PatientDTO> getAllPatients(int pageNo,int pageSize){
        return patientRepository.findAllPatient(PageRequest.of(pageNo,pageSize))
                .stream()
                .map(patient ->
                    modelMapper.map(patient,PatientDTO.class)
                ).toList();
    }


}
