package com.example.youtube.hospitalManagement.service;


import com.example.youtube.hospitalManagement.entity.Appointment;
import com.example.youtube.hospitalManagement.entity.Doctor;
import com.example.youtube.hospitalManagement.entity.Patient;
import com.example.youtube.hospitalManagement.repository.AppointmentRepository;
import com.example.youtube.hospitalManagement.repository.DoctorRepository;
import com.example.youtube.hospitalManagement.repository.PatientRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private  final DoctorRepository doctorRepository;
    private  final PatientRespository patientRespository;

    @Transactional
    public  Appointment createNewAppointment (Appointment appointment,Long doctorId, Long patientId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRespository.findById(patientId).orElseThrow();


        if(appointment.getId()!=null)throw new IllegalArgumentException("appointment shouldnot exixts");
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointmentList().add(appointment); //to maintain bidirectional mapping

       return appointmentRepository.save(appointment);



    }

    @Transactional
    public Appointment reassignAppointment (Long appointemntId,Long doctorId ){
        Appointment appointment = appointmentRepository.findById(appointemntId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor); //checking dirty reads
        doctor.getAppointments().add(appointment); // just for bidirectional mapping
        return appointment;

    }
}
