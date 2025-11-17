package com.example.backend.model;

public class VerifyResponse {

    private boolean valid;

    public VerifyResponse(boolean valid) {
        this.valid = valid;
    }

    public boolean isValid() {
        return valid;
    }
}
