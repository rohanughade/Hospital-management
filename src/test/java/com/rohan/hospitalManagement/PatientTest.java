package com.rohan.hospitalManagement;

import com.rohan.hospitalManagement.dto.BloodGroupCountResponse;
import com.rohan.hospitalManagement.entity.Patient;
import com.rohan.hospitalManagement.repository.PatientRepository;
import com.rohan.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    void testFindAll(){
      List<Patient> patientList= patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    void testTransactionalMethod() {
//        Patient patient = patientService.getPatientById(1L);
//        Patient patient =patientRepository.findByName("John Doe");
//        List<Patient> patientList= patientRepository.findByBirthDateOrEmail(LocalDate.of(1975,12,3),"janesmith@hh.com");
//        List<Patient> patientList = patientRepository.findByNameContainingOrderByBirthDateDesc("hn");
//        List<Patient> patientList = patientRepository.findByBloodGroup("A+");
//        List<Patient> patientList = patientRepository.findBornAfter(LocalDate.of(1986,1,1));
//        List<Patient> patientList = patientRepository.findAllPatient();
//        for (Patient patient:patientList) {
//            System.out.println(patient);
//        }
//        List<Object[]> countList = patientRepository.countByBloodGroup();
//        for (Object[] a:countList){
//            System.out.println(a[0]+": "+a[1]);
//        }

//        int row = patientRepository.updatePatient("Rider",1l);
//        List<BloodGroupCountResponse> countList = patientRepository.countByBloodGroup();
//        for (BloodGroupCountResponse response:countList){
//            System.out.println(response);
//    }

        Page<Patient> list = patientRepository.findAllPatient(PageRequest.of(1,2, Sort.by("name")));
        for (Patient i:list){
            System.out.println(i);

    }

        }


    }


