package org.bootcamp.userservice.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mst_user")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity extends BaseEntity {

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String password;
}
