package com.interiordesign.service;


import com.interiordesign.dto.LoginRequestDTO;
import com.interiordesign.dto.LoginResponseDTO;
import com.interiordesign.entity.AdminUser;
import com.interiordesign.exception.InvalidCredentialsException;
import com.interiordesign.repository.AdminUserRepository;
import com.interiordesign.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponseDTO login(LoginRequestDTO dto) {
        AdminUser admin = adminUserRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(dto.getPassword(), admin.getPassword())) {
            throw new InvalidCredentialsException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(admin.getUsername());

        return LoginResponseDTO.builder()
                .token(token)
                .username(admin.getUsername())
                .tokenType("Bearer")
                .build();
    }
}