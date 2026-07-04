package edu.steve.java_spring.security;

import edu.steve.java_spring.service.user.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Exposition de l'AuthenticationManager via la configuration existante.
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    // Déclaration d'un bean DaoAuthenticationProvider utilisant notre service personnalisé.
    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(
          CustomUserDetailsService customUserDetailsService,
          PasswordEncoder passwordEncoder
    ) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(customUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    // AuthenticationEntryPoint personnalisé pour renvoyer un message d'erreur au format JSON.
    @Bean
    public AuthenticationEntryPoint restAuthenticationEntryPoint() {
        return (request, response, authException) -> {
            response.setContentType("application/json;charset=UTF-8");
            // Ici, nous utilisons le statut 401 (Unauthorized)
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            PrintWriter writer = response.getWriter();
            // Renvoyer un JSON contenant le message d'erreur
            writer.write("{\"error\": \"" + authException.getMessage() + "\"}");
            writer.flush();
        };
    }

    // Configuration de la chaîne de sécurité, ajoutant le provider personnalisé, le filtre JWT,
    // et autorisant l'accès aux endpoints /auth/** pour que le backend puisse renvoyer des messages d'erreur personnalisés.
    @Bean
    public SecurityFilterChain securityFilterChain(
          HttpSecurity http,
          DaoAuthenticationProvider daoAuthenticationProvider,
          JwtAuthenticationFilter jwtAuthenticationFilter
    ) throws Exception {
        http
              .cors(Customizer.withDefaults())
              .csrf(AbstractHttpConfigurer::disable)
              .authenticationProvider(daoAuthenticationProvider)
              .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
              .authorizeHttpRequests(
                    authz ->
                          authz
                                // Autoriser l'accès public pour la récupération des catégories en GET
                                .requestMatchers(HttpMethod.GET, "/categories").permitAll()
                                .requestMatchers(HttpMethod.GET, "/equipments").permitAll()
                                // Autoriser l'accès public pour l'authentification
                                .requestMatchers("/auth/**").permitAll()
//                                .requestMatchers(HttpMethod.POST, "/users/**").permitAll()
                                // Pour les autres endpoints, exiger une authentification
                                .anyRequest().authenticated()
              )
              .exceptionHandling(exception ->
                    exception
                          .authenticationEntryPoint(restAuthenticationEntryPoint())
              );
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}