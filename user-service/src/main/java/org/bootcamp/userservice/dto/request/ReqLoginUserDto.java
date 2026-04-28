package org.bootcamp.userservice.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReqLoginUserDto {

    @NotBlank(message = "email wajib diisi")
    private String email;

    @NotBlank(message = "password wajib diisi")
    private String password;
}
