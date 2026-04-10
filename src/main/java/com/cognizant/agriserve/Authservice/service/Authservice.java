package com.cognizant.agriserve.Authservice.service;

import com.cognizant.agriserve.Authservice.dto.*;
import com.cognizant.agriserve.Authservice.feignclient.UserClient;
import com.cognizant.agriserve.Authservice.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class Authservice{
    private final UserClient userClient;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public String register(RegisterRequestDTO dto){
      return userClient.register(dto);
    }

    public LoginResponseDTO login(LoginrequestDTO dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        if (userDetails == null) {
            throw new RuntimeException("Authentication failed: user details not found");
        }

        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        if (roles.isEmpty()) {
            throw new RuntimeException("No roles assigned to the user");
        }

        String token = jwtUtil.generateToken(userDetails.getUsername(), roles);

        return new LoginResponseDTO(token);
    }

}
