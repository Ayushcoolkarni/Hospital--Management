package com.example.youtube.hospitalManagement.entity;


import com.example.youtube.hospitalManagement.entity.type.BloodGrouptype;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity

@Setter
@Getter
@ToString
@Table(
        name = "patient",
        uniqueConstraints = {
//                @UniqueConstraint(name = "unique_patient_email",columnNames = {"email"}),
                @UniqueConstraint(columnNames = {"name","birthdate"})
        },
        indexes = {
                @Index(name = "idx_patient_birthdate",columnList = "birthdate")
        }
)


public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column( nullable = false , length = 50 )
    private String name;


    @Column(name = "birthdate")
    private LocalDate birthdate;

    @Column(unique = true, nullable = false)
    private String email;


    private String gender;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "blood_group", nullable = false)
    private BloodGrouptype bloodGroup;


    @OneToOne(cascade = {CascadeType.MERGE,CascadeType.PERSIST })
    @JoinColumn(name = "patient_insurance_id") //owner side
    @ToString.Exclude
    @JsonIgnore
    private Insurance insurance;


    @OneToMany(mappedBy = "patient",cascade = {CascadeType.REMOVE},orphanRemoval = true,fetch = FetchType.EAGER)
    @ToString.Exclude
    private List<Appointment>appointmentList = new ArrayList<>();
}
