package com.projectexpense.projectexpense.service;

import com.projectexpense.projectexpense.dto.UserRegistrationDto;
import com.projectexpense.projectexpense.model.User;
import com.projectexpense.projectexpense.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public User registerUser(UserRegistrationDto registrationDto) {
        User user = new User();
        user.setName(registrationDto.getName());
        user.setEmail(registrationDto.getEmail());
        
        // ✅ Hash the password before saving
        String hashedPassword = passwordEncoder.encode(registrationDto.getPassword());
        user.setPasswordHash(hashedPassword);

        return userRepository.save(user);
    }

    public boolean emailExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }
}


//package com.projectexpense.projectexpense.service;
//
//import com.projectexpense.projectexpense.dto.UserRegistrationDto;
//import com.projectexpense.projectexpense.model.User;
//import com.projectexpense.projectexpense.repository.UserRepository;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//public class UserService {
//
//  private final UserRepository userRepository;
//  private final BCryptPasswordEncoder passwordEncoder;
//
//  public UserService(UserRepository userRepository) {
//      this.userRepository = userRepository;
//      this.passwordEncoder = new BCryptPasswordEncoder();
//  }
//
//  public User registerUser(UserRegistrationDto registrationDto) {
//      User user = new User();
//      user.setName(registrationDto.getName());
//      user.setEmail(registrationDto.getEmail());
//      user.setPasswordHash(passwordEncoder.encode(registrationDto.getPassword()));
//      return userRepository.save(user);
//  }
//
//  public boolean emailExists(String email) {
//      return userRepository.findByEmail(email).isPresent();
//  }
//}

