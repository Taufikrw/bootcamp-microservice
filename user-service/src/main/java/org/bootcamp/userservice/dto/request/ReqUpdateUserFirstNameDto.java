package org.bootcamp.userservice.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReqUpdateUserFirstNameDto {

    @NotBlank(message = "first name wajib diisi")
    private String firstName;
}
