package org.bootcamp.userservice.services.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bootcamp.userservice.dto.request.ReqCreateUserDto;
import org.bootcamp.userservice.dto.request.ReqUpdateUserFirstNameDto;
import org.bootcamp.userservice.dto.response.ResCreateUserDto;
import org.bootcamp.userservice.entities.UserEntity;
import org.bootcamp.userservice.exceptions.BadRequestException;
import org.bootcamp.userservice.exceptions.DataNotFoundException;
import org.bootcamp.userservice.repositories.UserRepository;
import org.bootcamp.userservice.services.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ResCreateUserDto createUser(ReqCreateUserDto request) {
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
    public ResCreateUserDto getUserById(Long id) {
        Optional<UserEntity> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            throw new DataNotFoundException("User not found");
        }
        UserEntity user = userOpt.get();
        return ResCreateUserDto.fromEntity(user);
    }

    @Override
    public List<ResCreateUserDto> getUserByFirstName(String firstName) {
        List<UserEntity> users = userRepository.findAllByFirstNameNative(firstName);
        if (users.isEmpty()) {
            throw new DataNotFoundException("User not found");
        }

        List<ResCreateUserDto> userList = new ArrayList<>();
        users.forEach(user -> {
            userList.add(ResCreateUserDto.fromEntity(user));
        });
        return userList;
    }

    @Override
    public ResCreateUserDto updateById(Long id, ReqUpdateUserFirstNameDto request) {
        Optional<UserEntity> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            throw new DataNotFoundException("User not found");
        }
        UserEntity user = userOpt.get();
        user.setFirstName(request.getFirstName());
        UserEntity editedUser = userRepository.save(user);

        return ResCreateUserDto.fromEntity(editedUser);
    }

    @Override
    public void deleteById(Long id) {
        boolean isUserExists = userRepository.existsById(id);
        if (!isUserExists) {
            throw new DataNotFoundException("User not found");
        }

        userRepository.deleteById(id);
    }
}
