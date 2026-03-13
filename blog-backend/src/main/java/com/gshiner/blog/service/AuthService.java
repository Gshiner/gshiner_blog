package com.gshiner.blog.service;

import com.gshiner.blog.dto.LoginRequest;
import com.gshiner.blog.dto.RegisterRequest;

import java.util.Map;

public interface AuthService {
    
    Map<String, Object> login(LoginRequest request);
    
    Map<String, Object> register(RegisterRequest request);
}
