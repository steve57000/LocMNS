package edu.steve.java_spring.controller;

import edu.steve.java_spring.dto.UserDto;
import edu.steve.java_spring.payload.JwtAuthenticationResponse;
import edu.steve.java_spring.payload.LoginRequest;
import edu.steve.java_spring.security.CurrentUser;
import edu.steve.java_spring.security.CustomUserDetails;
import edu.steve.java_spring.service.auth.AuthenticationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final AuthenticationService authenticationService;

    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/login")
    public ResponseEntity<JwtAuthenticationResponse> login(@RequestBody LoginRequest loginRequest) {
        logger.info("Tentative de connexion pour l'email: {}", loginRequest.getEmail());
        JwtAuthenticationResponse response = authenticationService.login(loginRequest);
        logger.info("Authentification réussie pour {}", loginRequest.getEmail());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<UserDto> getCurrentUser(@CurrentUser CustomUserDetails currentUser) {
        return ResponseEntity.ok(UserDto.fromEntity(currentUser.getUser()));
    }

}
