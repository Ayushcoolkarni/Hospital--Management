package com.example.youtube.hospitalManagement.dto;


import com.example.youtube.hospitalManagement.entity.type.BloodGrouptype;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupCountResponseEntity {

    private BloodGrouptype bloodGrouptype;
    private Long count;
}
