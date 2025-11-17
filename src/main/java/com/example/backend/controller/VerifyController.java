package com.example.backend.controller;

import com.example.backend.model.VerifyRequest;
import com.example.backend.model.VerifyResponse;
import com.example.backend.service.VerifyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/verify")
public class VerifyController {

    private final VerifyService verifyService;

    public VerifyController(VerifyService verifyService) {
        this.verifyService = verifyService;
    }

    @PostMapping
    public VerifyResponse verify(@Valid @RequestBody VerifyRequest request) {
        boolean result = verifyService.verifyDocument(request.getDocumentId());
        return new VerifyResponse(result);
    }
}

