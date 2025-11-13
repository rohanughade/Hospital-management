package com.rohan.hospitalManagement.service;

import com.rohan.hospitalManagement.dto.AppointmentDTO;
import com.rohan.hospitalManagement.dto.CreateAppointmentDTO;
import com.rohan.hospitalManagement.entity.Appointment;
import com.rohan.hospitalManagement.entity.Doctor;
import com.rohan.hospitalManagement.entity.Patient;
import com.rohan.hospitalManagement.repository.AppointmentRepository;
import com.rohan.hospitalManagement.repository.DoctorRepository;
import com.rohan.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public AppointmentDTO createAppointment(CreateAppointmentDTO createAppointmentDTO){
        Doctor doctor = doctorRepository.findById(createAppointmentDTO.getDoctorId()).orElseThrow();
        Patient patient  = patientRepository.findById(createAppointmentDTO.getPatientId()).orElseThrow();
        Appointment appointment = Appointment.builder()
                .appointmentTime(createAppointmentDTO.getAppointmentTime())
                .reason(createAppointmentDTO.getReason())
                .build();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        patient.getAppointments().add(appointment);
        doctor.getAppointments().add(appointment);
        return modelMapper.map(appointment,AppointmentDTO.class);

    }

    @Transactional
    public AppointmentDTO reAssignAppointment(Long appointmentId,Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        appointment.setDoctor(doctor);
        doctor.getAppointments().add(appointment);
        return modelMapper.map(appointment,AppointmentDTO.class);
    }

    @Transactional
    public List<AppointmentDTO> getAllAppointmentsByDoctor(Long doctorId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        return doctor.getAppointments()
                .stream()
                .map((element) -> modelMapper.map(element, AppointmentDTO.class))
                .toList();
    }

    @Transactional
    public List<AppointmentDTO> getAllAppointmentsByPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        return patient.getAppointments()
                .stream()
                .map((element) -> modelMapper.map(element, AppointmentDTO.class))
                .toList();
    }

}
