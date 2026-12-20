package com.ethan.rubato.auth.service;

import com.ethan.rubato.auth.mapper.UserMapper;
import com.ethan.rubato.common.exception.BusinessRuleException;
import com.ethan.rubato.auth.dto.AuthResponse;
import com.ethan.rubato.auth.dto.LoginRequest;
import com.ethan.rubato.auth.dto.RegisterRequest;
import com.ethan.rubato.auth.dto.UserResponse;
import com.ethan.rubato.auth.repository.AppUserRepository;
import com.ethan.rubato.repertoire.entity.AppUser;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserMapper userMapper;

    public UserResponse register(RegisterRequest request){
        String email = request.email().trim().toLowerCase();

        if(repository.existsByEmail(email)){
          throw new BusinessRuleException("Email déjà utilisé");
        }
        AppUser appUser = new AppUser();
        appUser.setEmail(email);
        appUser.setUsername(request.username().trim());
        appUser.setPasswordHash(passwordEncoder.encode(request.password()));

        AppUser saved = repository.save(appUser);

        return userMapper.appUserToResponse(saved);
    }
    public AuthResponse login(LoginRequest request) {
        String email = request.email().trim().toLowerCase();

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, request.password())
            );
        } catch (AuthenticationException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect");
        }
        AppUser appUser = repository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("Utilisateur introuvable"));
        String token = jwtService.generateToken(appUser.getEmail());
        UserResponse user = userMapper.appUserToResponse(appUser);
        return new AuthResponse(token, user);
    }
}
