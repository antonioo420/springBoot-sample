package com.example.backend.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VerifyServiceTest {

    private final VerifyService service = new VerifyService();

    @Test
    void validDocumentShouldReturnTrue() {
        assertTrue(service.verifyDocument("123456"));
    }

    @Test
    void shortDocumentShouldReturnFalse() {
        assertFalse(service.verifyDocument("123"));
    }
}

