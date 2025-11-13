package com.rohan.hospitalManagement.repository;

import com.rohan.hospitalManagement.dto.BloodGroupCountResponse;
import com.rohan.hospitalManagement.entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {
    Patient findByName(String s);
    List<Patient> findByBirthDateOrEmail(LocalDate date,String email);

    List<Patient> findByBirthDateAndEmail(LocalDate of, String mail);
    List<Patient> findByBirthDateBetween(LocalDate start,LocalDate end);
    List<Patient> findByNameContainingOrderByBirthDateDesc(String s);

    @Query("select p from Patient p where p.bloodGroup = ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroup") String bg);

    @Query("select p from Patient p where p.birthDate > :date")
    List<Patient> findBornAfter(@Param("date")LocalDate date);

    @Query("select new com.rohan.hospitalManagement.dto.BloodGroupCountResponse( p.bloodGroup, count(p) ) from Patient p group by p.bloodGroup")
//    List<Object[]> countByBloodGroup();
    List<BloodGroupCountResponse> countByBloodGroup();

    @Query(value = "SELECT * FROM patient",nativeQuery = true)
    Page<Patient> findAllPatient(Pageable pageable);

    @Transactional
    @Modifying
    @Query("UPDATE Patient p SET p.name = :name WHERE id = :id")
    int updatePatient(@Param("name")String name,@Param("id") Long id);
}
