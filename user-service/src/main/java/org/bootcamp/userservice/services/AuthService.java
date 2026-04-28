package org.bootcamp.userservice.services;

import org.bootcamp.userservice.dto.request.ReqCreateUserDto;
import org.bootcamp.userservice.dto.request.ReqLoginUserDto;
import org.bootcamp.userservice.dto.response.ResCreateUserDto;
import org.bootcamp.userservice.dto.response.ResLoginUserDto;

public interface AuthService {
    ResCreateUserDto register(ReqCreateUserDto request);

    ResLoginUserDto login(ReqLoginUserDto request);
}
