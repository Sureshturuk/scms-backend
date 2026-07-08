package com.scms.serviceImpl;

import com.scms.dto.LoginRequestDTO;
import com.scms.dto.LoginResponseDTO;
import com.scms.entity.User;
import com.scms.exception.InvalidCredentialsException;
import com.scms.repository.UserRepository;
import com.scms.service.AuthService;
import com.scms.util.PasswordUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid username or password"));

        if (!PasswordUtil.matches(request.getPassword(), user.getPassword())) {
            log.warn("Failed login attempt for username '{}'", request.getUsername());
            throw new InvalidCredentialsException("Invalid username or password");
        }

        log.info("User '{}' logged in successfully", user.getUsername());

        return LoginResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .role(user.getRole())
                .message("Login successful")
                .build();
    }
}