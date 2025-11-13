package com.rohan.hospitalManagement;

import com.rohan.hospitalManagement.entity.Insurance;
import com.rohan.hospitalManagement.entity.Patient;
import com.rohan.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTest {
    @Autowired
   private InsuranceService insuranceService;
    @Test
    void insuranceTest(){
        Insurance insurance  = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2026,6,12))
                .build();
//       Patient patient= insuranceService.assignInsuranceToPatient(insurance,1l);
//        System.out.println(patient);

//        Patient patient1 = insuranceService.deAssociateInsurance(patient.getId());
    }

}
