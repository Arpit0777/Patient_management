
package com.pm.auth_service.security;

import com.pm.auth_service.entity.User;
import com.pm.auth_service.repository.UserRepository;
import com.pm.auth_service.entity.UserStatus;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public DatabaseUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) {

        User user = userRepository.findByEmailIgnoreCase(email.trim())
                .orElseThrow(() ->
                        new UsernameNotFoundException("Invalid credentials"));

        String[] authorities = user.getRoles()
                .stream()
                .map(role -> "ROLE_" + role.getCode())
                .toArray(String[]::new);

        boolean locked = user.getStatus() == UserStatus.LOCKED;
        boolean disabled =
                user.getStatus() == UserStatus.DISABLED
                        || !user.isEmailVerified();

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPasswordHash())
                .authorities(authorities)
                .accountLocked(locked)
                .disabled(disabled)
                .build();
    }
}