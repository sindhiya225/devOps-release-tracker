package com.project.devops.service;

import com.project.devops.dto.AuthResponse;
import com.project.devops.dto.LoginRequest;
import com.project.devops.dto.UserCreateRequest;
import com.project.devops.model.User;
import com.project.devops.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager, UserService userService, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
        this.jwtService = jwtService;
    }

    public AuthResponse register(UserCreateRequest request) {
        var userResponse = userService.createUser(request);
        User user = userService.getUserEntity(userResponse.id());
        return new AuthResponse(jwtService.generateToken(user), userResponse);
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        User user = userService.getUserByEmail(request.email());
        return new AuthResponse(jwtService.generateToken(user), userService.toResponse(user));
    }
}
