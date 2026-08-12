package com.pawanjha.auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequestDTO {

    @NotBlank(message="First name validation working")
    private String firstName;

    private String lastName;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min=8, max=100)
    private String password;

    @NotBlank
    @Pattern(regexp = "^[6-9][0-9]{9}$", message="Invalid mobile number")
    private String mobileNumber;
}
