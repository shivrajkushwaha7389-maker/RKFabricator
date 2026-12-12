
package com.rkfabricator.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class PasswordGeneratorController {

    private final PasswordEncoder passwordEncoder;

    public PasswordGeneratorController(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/generate-hash")
    public Map<String, String> generateHash(
            @RequestBody Map<String, String> request) {

        String password = request.get("password");

        return Map.of("hash", passwordEncoder.encode(password));
    }
}

