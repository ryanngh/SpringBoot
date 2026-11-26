package com.ryan.springboot4.service;

import com.ryan.springboot4.dto.RegisterRequest;
import com.ryan.springboot4.dto.UserForm;
import com.ryan.springboot4.entity.Role;
import com.ryan.springboot4.entity.User;
import com.ryan.springboot4.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(RegisterRequest req) {
        String username = req.getUsername().trim();
        String email = req.getEmail().trim();

        if (!req.getPassword().equals(req.getConfirmPassword())) {
            throw new IllegalArgumentException("Password and confirm password do not match.");
        }
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username is already taken.");
        }
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email is already registered.");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setFullName(req.getFullName().trim());
        user.setEmail(email);
        user.setPhone(req.getPhone() != null ? req.getPhone().trim() : null);
        user.setRole(Role.USER);
        user.setEnabled(true);
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public Page<User> search(String keyword, int page, int size) {
        int safePage = Math.max(0, page);
        int safeSize = Math.min(Math.max(1, size), 50);
        Pageable pageable = PageRequest.of(safePage, safeSize, Sort.by(Sort.Direction.DESC, "id"));
        String normalized = keyword != null ? keyword.trim() : null;
        return userRepository.searchUsers(normalized, pageable);
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + id));
    }

    public User createUser(UserForm form) {
        String username = form.getUsername().trim();
        String email = form.getEmail().trim();

        if (form.getPassword() == null || form.getPassword().trim().length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters when creating a user.");
        }
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username is already taken.");
        }
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email is already registered.");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setFullName(form.getFullName().trim());
        user.setEmail(email);
        user.setPhone(form.getPhone() != null ? form.getPhone().trim() : null);
        user.setRole(form.getRole() != null ? form.getRole() : Role.USER);
        user.setEnabled(form.isEnabled());
        return userRepository.save(user);
    }

    public User updateUser(Long id, UserForm form) {
        User user = findById(id);
        String username = form.getUsername().trim();
        String email = form.getEmail().trim();

        if (userRepository.existsByUsernameAndIdNot(username, id)) {
            throw new IllegalArgumentException("Username is already taken.");
        }
        if (userRepository.existsByEmailAndIdNot(email, id)) {
            throw new IllegalArgumentException("Email is already registered.");
        }

        user.setUsername(username);
        if (form.getPassword() != null && !form.getPassword().isBlank()) {
            if (form.getPassword().trim().length() < 6) {
                throw new IllegalArgumentException("New password must be at least 6 characters.");
            }
            user.setPassword(passwordEncoder.encode(form.getPassword()));
        }
        user.setFullName(form.getFullName().trim());
        user.setEmail(email);
        user.setPhone(form.getPhone() != null ? form.getPhone().trim() : null);
        user.setRole(form.getRole() != null ? form.getRole() : Role.USER);
        user.setEnabled(form.isEnabled());
        return userRepository.save(user);
    }

    public void deleteUser(Long id, String currentUsername) {
        User user = findById(id);
        if (currentUsername != null && user.getUsername().equalsIgnoreCase(currentUsername)) {
            throw new IllegalArgumentException("You cannot delete your own currently logged-in account.");
        }
        userRepository.delete(user);
    }

    @Transactional(readOnly = true)
    public long countAll() {
        return userRepository.count();
    }
}
