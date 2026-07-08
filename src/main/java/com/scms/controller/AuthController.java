package com.scms.controller;

import com.scms.dto.ApiResponseDTO;
import com.scms.dto.LoginRequestDTO;
import com.scms.dto.LoginResponseDTO;
import com.scms.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class AuthController {

    private final AuthService authService;

    // Manual constructor (instead of Lombok)
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponseDTO<LoginResponseDTO>> login(
            @Valid @RequestBody LoginRequestDTO request) {

        LoginResponseDTO response = authService.login(request);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponseDTO.success("Login successful", response));
    }
}