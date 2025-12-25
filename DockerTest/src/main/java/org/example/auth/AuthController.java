package org.example.auth;

import lombok.RequiredArgsConstructor;
import org.example.auth.dto.login.LoginRequest;
import org.example.auth.dto.login.LoginResponse;
import org.example.auth.dto.registration.RegistrationRequest;
import org.example.auth.dto.registration.RegistrationResponse;
import org.example.model.User;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public RegistrationResponse register(@RequestBody RegistrationRequest request) {
        return authService.register(request);
    }

    @GetMapping("/test")
    public String test() {
        return "OK";
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
