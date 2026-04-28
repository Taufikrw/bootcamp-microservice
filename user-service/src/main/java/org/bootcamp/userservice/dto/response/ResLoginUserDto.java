package org.bootcamp.userservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bootcamp.userservice.entities.UserEntity;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResLoginUserDto {

    private ResCreateUserDto user;

    private String token;

    public static ResLoginUserDto fromEntity(String token, UserEntity user) {
        if (user == null) {
            return null;
        }

        ResLoginUserDto dto = new ResLoginUserDto();
        dto.setToken(token);
        dto.setUser(ResCreateUserDto.fromEntity(user));
        return dto;
    }
}
