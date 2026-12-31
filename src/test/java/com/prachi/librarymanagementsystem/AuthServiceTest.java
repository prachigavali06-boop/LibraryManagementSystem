
package com.prachi.librarymanagementsystem;

import com.prachi.librarymanagementsystem.dto.AuthResponse;
import com.prachi.librarymanagementsystem.dto.LoginRequest;
import com.prachi.librarymanagementsystem.dto.RegisterRequest;
import com.prachi.librarymanagementsystem.model.User;
import com.prachi.librarymanagementsystem.repository.UserRepository;
import com.prachi.librarymanagementsystem.service.AuthService;
import com.prachi.librarymanagementsystem.service.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    void registerShouldCreateUserAndReturnToken() {
        RegisterRequest request =
                new RegisterRequest("prachi", "Prachi@123");

        when(userRepository.existsByUsername("prachi")).thenReturn(false);
        when(passwordEncoder.encode("Prachi@123")).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(jwtService.generateToken(any())).thenReturn("mock-jwt-token");

        AuthResponse response = authService.register(request);

        assertEquals("prachi", response.username());
        assertEquals("USER", response.role());
        assertEquals("mock-jwt-token", response.token());

        verify(passwordEncoder).encode("Prachi@123");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void registerShouldRejectDuplicateUsername() {
        RegisterRequest request =
                new RegisterRequest("prachi", "Prachi@123");

        when(userRepository.existsByUsername("prachi")).thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> authService.register(request)
        );

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void loginShouldReturnTokenForValidCredentials() {
        LoginRequest request =
                new LoginRequest("prachi", "Prachi@123");

        User user = new User("prachi", "encodedPassword", "USER");

        when(userRepository.findByUsername("prachi"))
                .thenReturn(Optional.of(user));
        when(jwtService.generateToken(any())).thenReturn("mock-jwt-token");

        AuthResponse response = authService.login(request);

        verify(authenticationManager).authenticate(any(
                UsernamePasswordAuthenticationToken.class));

        assertEquals("prachi", response.username());
        assertEquals("USER", response.role());
        assertEquals("mock-jwt-token", response.token());
    }

    @Test
    void loginShouldRejectInvalidCredentials() {
        LoginRequest request =
                new LoginRequest("prachi", "WrongPassword");

        when(authenticationManager.authenticate(any(
                UsernamePasswordAuthenticationToken.class)))
                .thenThrow(new org.springframework.security.authentication.BadCredentialsException(
                        "Invalid credentials"));

        assertThrows(
                org.springframework.security.authentication.BadCredentialsException.class,
                () -> authService.login(request)
        );

        verify(userRepository, never()).findByUsername("prachi");
    }
}
