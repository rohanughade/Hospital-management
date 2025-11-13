package com.rohan.hospitalManagement;

import com.rohan.hospitalManagement.entity.Appointment;
import com.rohan.hospitalManagement.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentTest {
    @Autowired
    private AppointmentService appointmentService;


//    void testCreateAppointment(){
//        Appointment appointment = Appointment.builder()
//                .appointmentTime(LocalDateTime.of(2025,11,1,12, 0, 0))
//                .reason("cancer").build();
//      Appointment a=  appointmentService.createAppointment(appointment, 1L, 1L);
//        System.out.println(a);
//
//    }

//    @Test
//    void testReAssignAppointment(){
//        Appointment appointment = appointmentService.reAssignAppointment(1L,2L);
//        System.out.println(appointment);
//    }
}
