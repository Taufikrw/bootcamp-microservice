package org.bootcamp.userservice.controllers;

import jakarta.validation.Valid;
import org.bootcamp.userservice.dto.request.ReqCreateUserDto;
import org.bootcamp.userservice.dto.request.ReqLoginUserDto;
import org.bootcamp.userservice.dto.response.BaseResponse;
import org.bootcamp.userservice.dto.response.ResCreateUserDto;
import org.bootcamp.userservice.dto.response.ResLoginUserDto;
import org.bootcamp.userservice.services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<BaseResponse<ResCreateUserDto>> register(
            @Valid @RequestBody ReqCreateUserDto request
    ) {
        ResCreateUserDto user = authService.register(request);
        BaseResponse<ResCreateUserDto> response = BaseResponse.success("Success Register User", user);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<BaseResponse<ResLoginUserDto>> login(
            @Valid @RequestBody ReqLoginUserDto request
    ) {
        ResLoginUserDto user = authService.login(request);
        BaseResponse<ResLoginUserDto> response = BaseResponse.success("Success Login User", user);
        return ResponseEntity.ok(response);
    }
}
