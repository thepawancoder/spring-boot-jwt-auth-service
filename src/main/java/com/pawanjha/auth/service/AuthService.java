package com.pawanjha.auth.service;

import com.pawanjha.auth.dto.request.LoginRequestDTO;
import com.pawanjha.auth.dto.request.RegisterRequestDTO;
import com.pawanjha.auth.dto.response.LoginResponseDTO;
import com.pawanjha.auth.dto.response.RegisterResponseDTO;

public interface AuthService {
    RegisterResponseDTO register(RegisterRequestDTO request);
    LoginResponseDTO login(LoginRequestDTO request);
}
