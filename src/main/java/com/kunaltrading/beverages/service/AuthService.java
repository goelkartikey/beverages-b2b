package com.kunaltrading.beverages.service;

import com.kunaltrading.beverages.model.User;
import com.kunaltrading.beverages.repository.UserRepository;
import com.kunaltrading.beverages.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public String register(String fullName, String email,
                           String password, String businessName, String phone) {

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already registered");
        }

        User user = User.builder()
                .fullName(fullName)
                .email(email)
                .password(passwordEncoder.encode(password))  // ALWAYS hash passwords!
                .businessName(businessName)
                .phone(phone)
                .role(User.Role.BUYER)  // Default role for new signups
                .build();

        userRepository.save(user);
        return jwtService.generateToken(user);
    }

    public String login(String email, String password) {
        // This throws an exception if credentials are wrong
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return jwtService.generateToken(user);
    }
}