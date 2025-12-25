package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.auth.dto.registration.RegistrationRequest;
import org.example.auth.dto.registration.RegistrationResponse;
import org.example.model.User;
import org.example.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public User findByEmail(String email) {
        return repository.findByEmail(email)
                .orElse(null);
    }

    public User save(User user) {
        return repository.save(user);
    }
}