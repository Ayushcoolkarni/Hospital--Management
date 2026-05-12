package com.example.youtube.hospitalManagement;

import com.example.youtube.hospitalManagement.entity.Appointment;
import com.example.youtube.hospitalManagement.entity.Insurance;
import com.example.youtube.hospitalManagement.service.AppointmentService;
import com.example.youtube.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
@Transactional
@Commit
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private AppointmentService appointmentService;
    @Test
    public void testInsurance(){
        Insurance insurance = Insurance.builder().
                policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030,12,12)
                ).build();

        insuranceService.assignInsuranceToPatient(insurance, 1L);

    }
    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,16,10,30))
                .reason("General Checkup")
                .build();

        var newAppointment = appointmentService.createNewAppointment(appointment,1L,2L);
        System.out.println(newAppointment);

        var updatedAppointment =   appointmentService.reassignAppointment(newAppointment.getId(),3L);
        System.out.println(updatedAppointment);
    }



}
