package com.cognizant.agriserve.Authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestDTO {
    private String email;
    private String password;
    private String name;
    private String dob;
    private String gender;
    private String address;
    private String contactInfo;
    private Double landSize;
    private String cropType;
}
