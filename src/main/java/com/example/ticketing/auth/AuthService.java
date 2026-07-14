package com.example.ticketing.auth;

import com.example.ticketing.config.JwtService;
import com.example.ticketing.exceptions.UserNotFound;
import com.example.ticketing.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;


    public @Nullable AuthResponse authenticate(AuthRequest authenticateRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authenticateRequest.getLoginName(),
                        authenticateRequest.getPassword()
                )
        );
        var user = userRepository.findByLoginName(authenticateRequest.getLoginName())
                .orElseThrow(() -> new UserNotFound("Invalid login name or password"));

        var jwtToken = jwtService.generateToken(user);
        return AuthResponse.builder()
                .token(jwtToken)
                .displayName(user.getDisplayName())
                .role(user.getRole().name())
                .build();
    }


}
