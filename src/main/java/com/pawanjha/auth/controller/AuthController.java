package com.pawanjha.auth.controller;

import com.pawanjha.auth.dto.request.LoginRequestDTO;
import com.pawanjha.auth.dto.request.RegisterRequestDTO;
import com.pawanjha.auth.dto.response.LoginResponseDTO;
import com.pawanjha.auth.dto.response.RegisterResponseDTO;
import com.pawanjha.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService=authService;
    }

    @PostMapping("/register")
    public RegisterResponseDTO register(@Valid @RequestBody RegisterRequestDTO request){
        return authService.register(request);
    }
    @PostMapping("/login")
    public LoginResponseDTO login(@Valid @RequestBody LoginRequestDTO request){
        return authService.login(request);
    }
}
