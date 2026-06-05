package ru.student.passwordvault.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.student.passwordvault.dto.GeneratePasswordRequest;
import ru.student.passwordvault.dto.GeneratedPasswordResponse;
import ru.student.passwordvault.service.PasswordGeneratorService;

@RestController
@RequestMapping("/api/generator")
@RequiredArgsConstructor
public class GeneratorController {
    private final PasswordGeneratorService service;

    @PostMapping
    public GeneratedPasswordResponse generate(@RequestBody GeneratePasswordRequest request) {
        return service.generate(request);
    }
}
