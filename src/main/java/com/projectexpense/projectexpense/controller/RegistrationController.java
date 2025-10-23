package com.projectexpense.projectexpense.controller;

import com.projectexpense.projectexpense.dto.UserRegistrationDto;
import com.projectexpense.projectexpense.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/auth")
public class RegistrationController {


    private final UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody UserRegistrationDto userDto) {
        if (userService.emailExists(userDto.getEmail())) {
            return ResponseEntity.badRequest().body("Email is already in use");
        }

        userService.registerUser(userDto);
        return ResponseEntity.ok("User registered successfully");
    }
}



//package com.projectexpense.projectexpense.controller;
//
//import com.projectexpense.projectexpense.dto.UserRegistrationDto;
//import com.projectexpense.projectexpense.service.UserService;
//import jakarta.validation.Valid;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/auth")
//public class RegistrationController {
//
//    private final UserService userService;
//
//    public RegistrationController(UserService userService) {
//        this.userService = userService;
//    }
//
//    @PostMapping("/register")
//    public ResponseEntity<String> registerUser(@Valid @RequestBody UserRegistrationDto userDto) {
//        if (userService.emailExists(userDto.getEmail())) {
//            return ResponseEntity.badRequest().body("Email is already in use");
//        }
//
//        userService.registerUser(userDto);
//        return ResponseEntity.ok("User registered successfully");
//    }
//}
//
//
