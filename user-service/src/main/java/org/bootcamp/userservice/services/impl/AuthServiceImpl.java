package org.bootcamp.userservice.services.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bootcamp.userservice.dto.request.ReqCreateUserDto;
import org.bootcamp.userservice.dto.request.ReqLoginUserDto;
import org.bootcamp.userservice.dto.response.ResCreateUserDto;
import org.bootcamp.userservice.dto.response.ResLoginUserDto;
import org.bootcamp.userservice.entities.UserEntity;
import org.bootcamp.userservice.exceptions.BadRequestException;
import org.bootcamp.userservice.exceptions.DataNotFoundException;
import org.bootcamp.userservice.repositories.UserRepository;
import org.bootcamp.userservice.services.AuthService;
import org.bootcamp.userservice.utils.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
@Slf4j
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public ResCreateUserDto register(ReqCreateUserDto request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists");
        }
        UserEntity user = new UserEntity();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        UserEntity savedUser = userRepository.save(user);

        return ResCreateUserDto.fromEntity(savedUser);
    }

    @Override
    public ResLoginUserDto login(ReqLoginUserDto request) {
        Optional<UserEntity> userOpt = userRepository.findByEmail(request.getEmail());
        if (userOpt.isEmpty()) {
            throw new BadRequestException("User not exists");
        }
        UserEntity user = userOpt.get();
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadRequestException("Email and password doesn't match");
        }

        return ResLoginUserDto.fromEntity(jwtUtil.generateToken(user.getEmail(), user.getId()), user);
    }
}
