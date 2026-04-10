package com.cognizant.agriserve.Authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LoginrequestDTO {
    String Email;
    String Password;
}
