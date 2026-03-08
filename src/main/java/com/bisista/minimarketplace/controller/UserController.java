package com.bisista.minimarketplace.controller;

import com.bisista.minimarketplace.dto.AddUserRequestDto;
import com.bisista.minimarketplace.dto.LoginDto;
import com.bisista.minimarketplace.dto.OrderDto;
import com.bisista.minimarketplace.dto.UserDto;
import com.bisista.minimarketplace.entity.User;
import com.bisista.minimarketplace.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Null;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.service.annotation.GetExchange;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody @Valid AddUserRequestDto addUserRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createNewUser(addUserRequestDto));
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody LoginDto loginDto) {
        String token;
        User user = userService.getUserByEmail(loginDto.getEmail());

        if (!user.getPassword().equals(loginDto.getPassword())) {
            throw new RuntimeException("Access Denied.");
        }
        token = UUID.randomUUID().toString();
        user.setToken(token);
        userService.save(user);
        return ResponseEntity.ok(token);
    }
}
