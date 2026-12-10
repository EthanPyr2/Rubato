package com.ethan.rubato.auth.service;

import com.ethan.rubato.auth.repository.AppUserRepository;
import com.ethan.rubato.repertoire.entity.AppUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserDetailsService implements UserDetailsService {

    private final AppUserRepository repository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

                AppUser appUser = repository.findByEmail(email.trim().toLowerCase())
                        .orElseThrow(() -> new UsernameNotFoundException("Utilisateur Introuvable"));
                return User.withUsername(appUser.getEmail())
                        .password(appUser.getPasswordHash())
                        .roles("USER")
                        .build();
    }
}
