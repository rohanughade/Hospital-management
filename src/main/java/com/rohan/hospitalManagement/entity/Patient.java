package com.rohan.hospitalManagement.entity;

import com.rohan.hospitalManagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import jdk.jfr.Timespan;
import jdk.jfr.Timestamp;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@ToString
@Table(
        name = "patient",
        uniqueConstraints ={
         @UniqueConstraint(name = "unique_patient_name_birthdate",columnNames = {"name","birthDate"})
        },
        indexes = {
                @Index(name = "idx_patient_birthdate",columnList = "birthDate")
        }

)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 40,nullable = false)
    private String name;
    private LocalDate birthDate;
    @Column(unique = true,nullable = false)
    private String email;
    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;
    @Timestamp
    @Column(updatable = false)
    private LocalDateTime timeStamp;

    @Column(length = 10)
    private String gender;

    @OneToOne(cascade = {CascadeType.ALL},orphanRemoval = true)
    @JoinColumn(name = "insurance_id")
    private Insurance insurance;


    @OneToMany(mappedBy = "patient",cascade = {CascadeType.REMOVE},orphanRemoval = true)

    @ToString.Exclude
    private List<Appointment> appointments;
}
