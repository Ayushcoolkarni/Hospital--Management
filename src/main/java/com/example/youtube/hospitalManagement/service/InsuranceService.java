package com.example.youtube.hospitalManagement.service;


import com.example.youtube.hospitalManagement.entity.Insurance;
import com.example.youtube.hospitalManagement.entity.Patient;
import com.example.youtube.hospitalManagement.repository.InsuranceRepository;
import com.example.youtube.hospitalManagement.repository.PatientRespository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor

public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRespository patientRespository;

@Transactional
    public Patient assignInsuranceToPatient(Insurance insurance,Long patientId){
        Patient patient = patientRespository.findById(patientId).orElseThrow(() ->
                new EntityNotFoundException("Patient not found witj id; "+patientId));


        patient.setInsurance(insurance);
        insurance.setPatient(patient); //bidirectional consistency

        return patient;
    }
}
