package org.bootcamp.productservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResUserDetailDto {

    private String fullName;

    private String email;

    private String phoneNumber;
}
