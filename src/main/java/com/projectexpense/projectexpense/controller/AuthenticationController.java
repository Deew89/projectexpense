package com.projectexpense.projectexpense.controller;

import com.projectexpense.projectexpense.dto.UserLoginDto;
import com.projectexpense.projectexpense.model.User;
import com.projectexpense.projectexpense.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthenticationController {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder; // ✅ add this

	public AuthenticationController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
	    this.userRepository = userRepository;
	    this.passwordEncoder = passwordEncoder;
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserLoginDto loginDto) {
	    User user = userRepository.findByEmail(loginDto.getEmail()).orElse(null);

	    // ✅ compare hashed password properly
	    if (user == null || !passwordEncoder.matches(loginDto.getPassword(), user.getPasswordHash())) {
	        return ResponseEntity.status(401).body("Invalid email or password");
	    }

	    Map<String, Object> response = new HashMap<>();
	    response.put("message", "Login successful");
	    response.put("userId", user.getId());
	    response.put("name", user.getName());

	    return ResponseEntity.ok(response);
	}
}
