package com.nextgen;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordHash {
    public static void main(String[] args) {
        PasswordEncoder enc = new BCryptPasswordEncoder(); // default strength = 10
        String raw = "nikola";
        String hashed = enc.encode(raw);
        System.out.println(hashed);
    }
}
