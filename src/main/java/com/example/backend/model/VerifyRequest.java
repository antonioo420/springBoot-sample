package com.example.backend.model;

import jakarta.validation.constraints.NotBlank;

public class VerifyRequest {

    @NotBlank
    private String documentId;

    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }
}
