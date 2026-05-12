package com.example.youtube.hospitalManagement.repository;


import com.example.youtube.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.example.youtube.hospitalManagement.entity.Patient;
import com.example.youtube.hospitalManagement.entity.type.BloodGrouptype;
import org.springframework.data.domain.Limit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PatientRespository extends JpaRepository<Patient,Long> {


//    Patient findByName(String name);
    List<Patient> findByName(String name);


    List<Patient> findByBirthdateOrEmail(LocalDate birthdate, String email);

    List<Patient> findByNameContaining(String query);

    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = ?1")
    List<Patient> findByBloodGroup(BloodGrouptype bloodGroup);

    @Modifying
    @Transactional
    @Query("update Patient p set p.name = :name where p.id = :id")
    int updateNameWithId(@Param("name") String name,@Param("id")Long id);

    @Query(
            "SELECT new com.example.youtube.hospitalManagement.dto.BloodGroupCountResponseEntity(" +
                    "p.bloodGroup, COUNT(p)) " +
                    "FROM Patient p GROUP BY p.bloodGroup"
    )

    List<BloodGroupCountResponseEntity> countEachBloodGroupType();

    @Query(value = "select  * from patient",nativeQuery = true)
    Page<Patient> findAllPatienst(Pageable pageable);

    @Transactional
    @Modifying
    @Query("UPDATE Patient p SET p.name = :name where p.id =id")
    int updateNameWithID(@Param("name")String name,@Param("id")Long id);


  //  @Query("SELECT p from Patient p LEFT join fetch p.appointmentList a left join fetch a.doctor")
    @Query("SELECT p from Patient p LEFT join fetch p.appointmentList ")
    List<Patient> findAllPatientWithAppointment();

    }

