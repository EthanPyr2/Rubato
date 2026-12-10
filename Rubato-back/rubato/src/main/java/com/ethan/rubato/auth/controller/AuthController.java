package com.ethan.rubato.auth.controller;

import com.ethan.rubato.auth.dto.AuthResponse;
import com.ethan.rubato.auth.dto.LoginRequest;
import com.ethan.rubato.auth.dto.RegisterRequest;
import com.ethan.rubato.auth.dto.UserResponse;
import com.ethan.rubato.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request){
        return authService.register(request);
    }
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request){
        return authService.login(request);
    }
}
