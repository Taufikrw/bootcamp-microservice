package org.bootcamp.userservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bootcamp.userservice.entities.UserEntity;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResCreateUserDto {

    private String fullName;

    private String email;

    private String phoneNumber;

    public static ResCreateUserDto fromEntity(UserEntity user) {
        if (user == null) {
            return null;
        }

        ResCreateUserDto dto = new ResCreateUserDto();
        dto.setFullName(user.getFirstName() + " " + user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setPhoneNumber(user.getPhoneNumber());
        return dto;
    }
}
