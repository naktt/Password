package ru.student.passwordvault.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.student.passwordvault.dto.PasswordEntryRequest;
import ru.student.passwordvault.entity.PasswordEntry;
import ru.student.passwordvault.service.PasswordEntryService;

import java.util.List;

@RestController
@RequestMapping("/api/entries")
@RequiredArgsConstructor
public class PasswordEntryController {
    private final PasswordEntryService service;

    @GetMapping
    public List<PasswordEntry> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public PasswordEntry one(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public PasswordEntry create(@RequestBody PasswordEntryRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public PasswordEntry update(@PathVariable Long id, @RequestBody PasswordEntryRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
