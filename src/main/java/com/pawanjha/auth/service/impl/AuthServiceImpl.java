package com.pawanjha.auth.service.impl;

import com.pawanjha.auth.dto.request.LoginRequestDTO;
import com.pawanjha.auth.dto.request.RegisterRequestDTO;
import com.pawanjha.auth.dto.response.LoginResponseDTO;
import com.pawanjha.auth.dto.response.RegisterResponseDTO;
import com.pawanjha.auth.entity.User;
import com.pawanjha.auth.entity.enums.AccountStatus;
import com.pawanjha.auth.entity.enums.Role;
import com.pawanjha.auth.repository.UserRepository;
import com.pawanjha.auth.security.JwtService;
import com.pawanjha.auth.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtService=jwtService;
    }

    @Override
    public RegisterResponseDTO register(RegisterRequestDTO request) {
       if(userRepository.findByEmail(request.getEmail()).isPresent()){
           throw new RuntimeException("Email already present");
       }

        User user=new User();
       user.setFirstName(request.getFirstName());
       user.setLastName(request.getLastName());
       user.setEmail(request.getEmail());
       user.setPassword(passwordEncoder.encode(request.getPassword()));
       user.setMobileNumber(request.getMobileNumber());
       user.setRole(Role.USER);
       user.setAccountStatus(AccountStatus.ACTIVE);
       user.setEmailVerified(false);

       User savedUser=userRepository.save(user);

       RegisterResponseDTO response= new RegisterResponseDTO();

        response.setId(savedUser.getId());
        response.setFirstName(savedUser.getFirstName());
        response.setLastName(savedUser.getLastName());
        response.setEmail(savedUser.getEmail());
        response.setMobileNumber(savedUser.getMobileNumber());
        response.setRole(savedUser.getRole().name());
        response.setAccountStatus(savedUser.getAccountStatus().name());
        response.setEmailVerified(savedUser.getEmailVerified());

        return response;
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        User user=userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email and Password"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Invalid email and Password");
        }
        if(user.getAccountStatus() != AccountStatus.ACTIVE){
            throw new RuntimeException("Account is" + user.getAccountStatus());
        }

        String token=jwtService.generateToken(user.getEmail());
        System.out.println(token);
        LoginResponseDTO response=new LoginResponseDTO();

        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());
        response.setAccountStatus(user.getAccountStatus().name());
        response.setEmailVerified(user.getEmailVerified());
        response.setToken(token);

        return response;
    }
}
