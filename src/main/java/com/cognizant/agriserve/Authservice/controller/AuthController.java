package com.cognizant.agriserve.Authservice.controller;

import com.cognizant.agriserve.Authservice.dto.*;
import com.cognizant.agriserve.Authservice.service.Authservice;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController{

    private  final Authservice authservice;

    @PostMapping("/register")
    public ResponseEntity<String>registeruser(@RequestBody RegisterRequestDTO registerRequestDTO){
      return ResponseEntity.status(HttpStatus.CREATED).body(authservice.register(registerRequestDTO));
    }

    @GetMapping("/login")
    public ResponseEntity<LoginResponseDTO>login(@RequestBody LoginrequestDTO loginrequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(authservice.login(loginrequestDTO));
    }
}
