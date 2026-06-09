package com.banglagym.gym.service;

import com.banglagym.gym.dto.AuthResponse;
import com.banglagym.gym.dto.LoginRequest;
import com.banglagym.gym.dto.RegisterRequest;
import com.banglagym.gym.model.Gym;
import com.banglagym.gym.model.User;
import com.banglagym.gym.repository.GymRepository;
import com.banglagym.gym.repository.UserRepository;
import com.banglagym.gym.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final GymRepository gymRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(GymRepository gymRepository,
                       UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.gymRepository = gymRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest req) {
        if (isBlank(req.gymName()) || isBlank(req.ownerName())
                || isBlank(req.email()) || isBlank(req.password())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Gym name, owner name, email and password are all required.");
        }
        String email = req.email().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This email is already registered.");
        }

        Gym gym = new Gym();
        gym.setName(req.gymName().trim());
        gym = gymRepository.save(gym);

        User user = new User();
        user.setGymId(gym.getId());
        user.setName(req.ownerName().trim());
        user.setEmail(email);
        user.setPhone(req.phone() == null ? "" : req.phone().trim());
        user.setPasswordHash(passwordEncoder.encode(req.password()));
        user.setRole("ADMIN");
        user = userRepository.save(user);

        String token = jwtService.generate(user.getId(), user.getGymId(), user.getRole(), user.getEmail());
        return new AuthResponse(token, user.getEmail(), user.getName(), user.getRole());
    }

    public AuthResponse login(LoginRequest req) {
        if (isBlank(req.email()) || isBlank(req.password())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email and password are required.");
        }
        String email = req.email().trim().toLowerCase();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password."));
        if (!passwordEncoder.matches(req.password(), user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password.");
        }
        String token = jwtService.generate(user.getId(), user.getGymId(), user.getRole(), user.getEmail());
        return new AuthResponse(token, user.getEmail(), user.getName(), user.getRole());
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
