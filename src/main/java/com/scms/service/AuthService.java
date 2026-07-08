package com.scms.service;

import com.scms.dto.LoginRequestDTO;
import com.scms.dto.LoginResponseDTO;

public interface AuthService {

    LoginResponseDTO login(LoginRequestDTO request);
}
