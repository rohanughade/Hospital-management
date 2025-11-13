package com.rohan.hospitalManagement.service;

import com.rohan.hospitalManagement.entity.Insurance;
import com.rohan.hospitalManagement.entity.Patient;
import com.rohan.hospitalManagement.repository.InsuranceRepository;
import com.rohan.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final PatientRepository patientRepository;
    private final InsuranceRepository insuranceRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance,Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow(()->new EntityNotFoundException("patient not found"));
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
        return patient;

    }
    @Transactional
   public Patient deAssociateInsurance(Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);
        return patient;
    }
}
