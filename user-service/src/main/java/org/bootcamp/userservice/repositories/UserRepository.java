package org.bootcamp.userservice.repositories;

import org.bootcamp.userservice.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);

    Boolean existsByEmail(String email);

    @Query(
            value = """
                        select * from mst_user where first_name = :firstName
                    """, nativeQuery = true)
    List<UserEntity> findAllByFirstNameNative(@Param("firstName") String fistName);

}
