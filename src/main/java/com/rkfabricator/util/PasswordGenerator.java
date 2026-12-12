
package com.rkfabricator.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "Ravi#@&";

        String hash = encoder.encode(password);

        System.out.println("Original Password: " + password);
        System.out.println("BCrypt Hash: " + hash);

    }
}
