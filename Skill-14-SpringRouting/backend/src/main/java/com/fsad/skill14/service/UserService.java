package com.fsad.skill14.service;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.server.ResponseStatusException;
import com.fsad.skill14.model.User;
import com.fsad.skill14.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder passwords = new BCryptPasswordEncoder(12);

    private static boolean valid(String value) {
        return value != null && !value.isBlank()
                && value.getBytes(java.nio.charset.StandardCharsets.UTF_8).length <= 72;
    }

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User register(User user) {
        if (user.getId() != null || !valid(user.getPassword())
                || user.getUsername() == null || user.getUsername().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid registration");
        }
        if (repo.findByUsername(user.getUsername()) != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username unavailable");
        }
        user.setPassword(passwords.encode(user.getPassword()));
        return repo.save(user);
    }

    public User login(String username, String password) {
        User user = repo.findByUsername(username);
        if (user != null && valid(password) && passwords.matches(password, user.getPassword())) {
            return user;
        }
        return null;
    }

    public User getUser(Long id) {
        return repo.findById(id).orElse(null);
    }
}
