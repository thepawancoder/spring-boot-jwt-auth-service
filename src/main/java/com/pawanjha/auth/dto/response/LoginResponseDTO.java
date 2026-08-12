package com.pawanjha.auth.dto.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoginResponseDTO {

    private Long id;
    private String firstName;
    private String email;
    private String role;
    private String accountStatus;
    private Boolean emailVerified;
    private String token;
}
