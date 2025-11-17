package com.example.backend.service;

import org.springframework.stereotype.Service;

@Service
public class VerifyService {

    public boolean verifyDocument(String documentId) {
        // Simulación: cualquier ID con longitud > 5 es "válido"
        return documentId != null && documentId.length() > 5;
    }
}
