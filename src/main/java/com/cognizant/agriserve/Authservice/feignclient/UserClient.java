package com.cognizant.agriserve.Authservice.feignclient;

import com.cognizant.agriserve.Authservice.dto.RegisterRequestDTO;
import com.cognizant.agriserve.Authservice.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name="USERSERVICE")
public interface UserClient {

    @PostMapping("/api/users/register")
    public String register(@RequestBody RegisterRequestDTO registerRequestDTO);

    @GetMapping("/api/users/byusername/{username}")
    public UserDTO login(@PathVariable String Username);
}
