package org.bootcamp.userservice.services;

import org.bootcamp.userservice.dto.request.ReqCreateUserDto;
import org.bootcamp.userservice.dto.request.ReqUpdateUserFirstNameDto;
import org.bootcamp.userservice.dto.response.ResCreateUserDto;

import java.util.List;

public interface UserService {
    ResCreateUserDto createUser(ReqCreateUserDto request);

    ResCreateUserDto getUserById(Long id);

    List<ResCreateUserDto> getUserByFirstName(String firstName);

    ResCreateUserDto updateById(Long id, ReqUpdateUserFirstNameDto request);

    void deleteById(Long id);
}
