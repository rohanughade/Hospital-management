package com.rohan.hospitalManagement.security;

import com.rohan.hospitalManagement.dto.LoginRequestDTO;
import com.rohan.hospitalManagement.dto.LoginResponseDTO;
import com.rohan.hospitalManagement.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword())
        );
        Users user = (Users) authentication.getPrincipal();
    }
}
