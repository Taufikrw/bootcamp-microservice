package org.bootcamp.userservice.controllers;

import jakarta.validation.Valid;
import org.bootcamp.userservice.dto.request.ReqCreateUserDto;
import org.bootcamp.userservice.dto.request.ReqUpdateUserFirstNameDto;
import org.bootcamp.userservice.dto.response.BaseResponse;
import org.bootcamp.userservice.dto.response.ResCreateUserDto;
import org.bootcamp.userservice.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<BaseResponse<ResCreateUserDto>> createUser(
            @Valid @RequestBody ReqCreateUserDto request
    ) {
        ResCreateUserDto user = userService.createUser(request);
        BaseResponse<ResCreateUserDto> response = BaseResponse.success("Success Create User", user);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<ResCreateUserDto>> getUserById(
            @PathVariable Long id
    ) {
        ResCreateUserDto user = userService.getUserById(id);
        BaseResponse<ResCreateUserDto> response = BaseResponse.success("Success Get User", user);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<ResCreateUserDto>>> getUserByFirstName(
            @RequestParam(required = false) String firstName
    ) {
        List<ResCreateUserDto> users = userService.getUserByFirstName(firstName);
        BaseResponse<List<ResCreateUserDto>> response = BaseResponse.success("Success get user by fist name", users);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<ResCreateUserDto>> updateById(
            @PathVariable Long id,
            @RequestBody ReqUpdateUserFirstNameDto request
    ) {
        ResCreateUserDto user = userService.updateById(id, request);
        BaseResponse<ResCreateUserDto> response = BaseResponse.success("Success Edit", user);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Object>> deleteById(
            @PathVariable Long id
    ) {
        userService.deleteById(id);
        BaseResponse<Object> response = BaseResponse.success("Success Delete", null);
        return ResponseEntity.ok(response);
    }
}
