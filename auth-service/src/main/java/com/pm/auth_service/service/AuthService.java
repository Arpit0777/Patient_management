
package com.pm.auth_service.service;

import com.pm.auth_service.dto.RegisterRequest;
import com.pm.auth_service.dto.RegisterResponse;
import com.pm.auth_service.entity.Role;
import com.pm.auth_service.entity.User;
import com.pm.auth_service.entity.UserStatus;
import com.pm.auth_service.exception.RoleNotFoundException;
import com.pm.auth_service.exception.UserAlreadyExistsException;
import com.pm.auth_service.repository.RoleRepository;
import com.pm.auth_service.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Service
public class AuthService {

    private static final String PATIENT_ROLE = "PATIENT";

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        String email = request.email().trim().toLowerCase();

        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new UserAlreadyExistsException(
                    "An account with this email already exists"
            );
        }

        // BCrypt has a 72-byte input limit.
        int passwordBytes = request.password()
                .getBytes(StandardCharsets.UTF_8).length;

        if (passwordBytes > 72) {
            throw new IllegalArgumentException(
                    "Password must not exceed 72 UTF-8 bytes"
            );
        }

        Role patientRole = roleRepository.findByCode(PATIENT_ROLE)
                .orElseThrow(() ->
                        new RoleNotFoundException(
                                "Default PATIENT role is not configured"
                        )
                );

        User user = new User();

        user.setFirstName(request.firstName().trim());
        user.setLastName(request.lastName().trim());
        user.setEmail(email);
        user.setPasswordHash(
                passwordEncoder.encode(request.password())
        );
        user.setStatus(UserStatus.ACTIVE);
        user.setEmailVerified(false);
        user.setPasswordChangedAt(
                OffsetDateTime.now(ZoneOffset.UTC)
        );

        user.addRole(patientRole);

        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(),
                savedUser.getStatus().name(),
                "Registration successful. Please verify your email."
        );
    }
}
