package org.bootcamp.userservice.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReqCreateUserDto {

    @NotBlank(message = "first name wajib diisi")
    private String firstName;

    @NotBlank(message = "last name wajib diisi")
    private String lastName;

    @NotBlank(message = "email wajib diisi")
    private String email;

    @NotBlank(message = "phone number wajib diisi")
    private String phoneNumber;

    @NotBlank(message = "password wajib diisi")
    private String password;
}
