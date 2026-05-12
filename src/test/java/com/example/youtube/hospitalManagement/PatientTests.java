package com.example.youtube.hospitalManagement;


import com.example.youtube.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.example.youtube.hospitalManagement.entity.Patient;
import com.example.youtube.hospitalManagement.entity.type.BloodGrouptype;
import com.example.youtube.hospitalManagement.repository.PatientRespository;
import com.example.youtube.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
@ActiveProfiles("test")
public class PatientTests {

    @Autowired
    private PatientRespository patientRespository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRespository(){

        List<Patient>patientList = patientRespository.findAllPatientWithAppointment();
        System.out.println(patientList);

        Patient p1 = new Patient();
        p1.setName("Test Patient");
        p1.setEmail("test.patient@example.com");
        p1.setBirthdate(LocalDate.of(2000, 1, 1));
        p1.setBloodGroup(BloodGrouptype.A_POSITIVE);

        patientRespository.save(p1);

        List<Patient> afterSave = patientRespository.findAll();
        System.out.println(afterSave);

    }


    @Test
    public void testTransactionMethods(){
//        Patient patient = patientService.getPatientById(1L);
//        Patient patient = patientRespository.findByName("Neha Iyer");
//        List<Patient> patient = patientRespository.findByName("Neha Iyer");
//        List<Patient> patientList = patientRespository.findByBirthdateOrEmail(LocalDate.of(2003,8,20)
//        ,"diya.patel@example.com");

//        List<Patient> patientList = patientRespository.findByNameContaining("A");

//        List<Patient> patientList = patientRespository.findByBloodGroup(BloodGrouptype.A_POSITIVE);
//        for (Patient patient: patientList) {
//            System.out.println(patient);
//        }

//        int rowsUpdated = patientRespository.updateNameWithId("Arav Sharma",1L);
//        System.out.println(rowsUpdated);

//
//        @Query("select  new com.example.youtube.hospitalManagement.dto.BloodGroupCountResponseEntity()" ,
//                "p.bloodgroup,count(p)) from Patient p group by p.bloodgroup ")
//        List<BloodGroupCountResponseEntity> countEachBloodGroupType();



//        List<BloodGroupCountResponseEntity> result = patientRespository.countEachBloodGroupType();
//        result.forEach(System.out::println);
//        List<BloodGroupCountResponseEntity> bloodGroupList = patientRespository.countEachBloodGroupType();
//        for(BloodGroupCountResponseEntity bloodGroupCountResponse :  bloodGroupList) {
//            System.out.println(bloodGroupCountResponse);
//        }


        Page<Patient> patientList = patientRespository.findAllPatienst(PageRequest.of(1,2));
        for (Patient patient:patientList){
            System.out.println(patient);
        }


    }
}
