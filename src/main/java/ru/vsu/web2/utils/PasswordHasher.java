package ru.vsu.web2.utils;

import org.springframework.stereotype.Service;

@Service
public class PasswordHasher {
    private final String SALT = "MEGA_PITERSKAYA_SALT";

    public String hashPassword(String password) {
        return Integer.toString((password + SALT).hashCode());
    }

    public boolean verifyPassword(String password, String hashedPassword) {
        return hashedPassword.equals(hashPassword(password));
    }
}
