package com.example.youtube.hospitalManagement.service;

import com.example.youtube.hospitalManagement.entity.Patient;
import com.example.youtube.hospitalManagement.repository.PatientRespository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PatientService {

    private final PatientRespository patientRespository;

    @Transactional
    public Patient getPatientById(Long id){
       Patient p1 = patientRespository.findById(id).orElseThrow();

        Patient p2 = patientRespository.findById(id).orElseThrow();

        p1.setName("Anish");

        return p1;
    }


}
