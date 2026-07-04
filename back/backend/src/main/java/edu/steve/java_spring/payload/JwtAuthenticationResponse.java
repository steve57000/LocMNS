package edu.steve.java_spring.payload;

import edu.steve.java_spring.dto.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtAuthenticationResponse {
    private String token;
    private UserDto user;
}
