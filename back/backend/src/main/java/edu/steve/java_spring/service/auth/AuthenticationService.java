package edu.steve.java_spring.service.auth;

import edu.steve.java_spring.dto.UserDto;
import edu.steve.java_spring.model.Users;
import edu.steve.java_spring.payload.JwtAuthenticationResponse;
import edu.steve.java_spring.payload.LoginRequest;
import edu.steve.java_spring.security.JwtTokenProvider;
import edu.steve.java_spring.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserService userService;

    @Autowired
    public AuthenticationService(AuthenticationManager authenticationManager, JwtTokenProvider tokenProvider, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
        this.userService = userService;
    }

    public JwtAuthenticationResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = tokenProvider.generateToken(loginRequest.getEmail());
        Users user = userService.findUserByEmail(loginRequest.getEmail());
        UserDto userDto = UserDto.fromEntity(user); // ✅ conversion propre

        return new JwtAuthenticationResponse(jwt, userDto);
    }
}
