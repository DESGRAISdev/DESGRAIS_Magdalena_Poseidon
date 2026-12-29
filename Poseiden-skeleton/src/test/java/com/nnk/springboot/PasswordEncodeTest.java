package com.nnk.springboot;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class PasswordEncodeTest {

    @Test
    void testPassword() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String pw = encoder.encode("123456");

        assertNotNull(pw);
        assertTrue(pw.startsWith("$2a$") || pw.startsWith("$2b$"));
        assertTrue(encoder.matches("123456", pw));
        System.out.println("[ " + pw + " ]");
    }
}

