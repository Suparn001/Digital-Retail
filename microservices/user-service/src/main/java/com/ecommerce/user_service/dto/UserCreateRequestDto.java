package com.ecommerce.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateRequestDto {

    @NotBlank(message="Name Required")
    private String name;
    @Email(message="Valid Email Required")
    @NotBlank(message="Email Required")
    private String email;
    @NotBlank(message="Password Required")
    @Size(min=6, message="Password must be atleast 6 characters")
    private String password;
    private String phone;
}
