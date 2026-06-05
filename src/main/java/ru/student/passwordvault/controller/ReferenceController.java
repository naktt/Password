package ru.student.passwordvault.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.student.passwordvault.entity.*;
import ru.student.passwordvault.repository.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReferenceController {
    private final UserAccountRepository userRepository;
    private final VaultRepository vaultRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final PasswordHistoryRepository historyRepository;
    private final PasswordGenerationPolicyRepository policyRepository;
    private final AuditLogRepository auditLogRepository;

    @GetMapping("/users")
    public List<UserAccount> users() {
        return userRepository.findAll();
    }

    @PostMapping("/users")
    public UserAccount createUser(@RequestBody UserAccount user) {
        return userRepository.save(user);
    }

    @GetMapping("/vaults")
    public List<Vault> vaults() {
        return vaultRepository.findAll();
    }

    @PostMapping("/vaults")
    public Vault createVault(@RequestBody Vault vault) {
        return vaultRepository.save(vault);
    }

    @GetMapping("/categories")
    public List<Category> categories() {
        return categoryRepository.findAll();
    }

    @PostMapping("/categories")
    public Category createCategory(@RequestBody Category category) {
        return categoryRepository.save(category);
    }

    @GetMapping("/tags")
    public List<Tag> tags() {
        return tagRepository.findAll();
    }

    @PostMapping("/tags")
    public Tag createTag(@RequestBody Tag tag) {
        return tagRepository.save(tag);
    }

    @GetMapping("/entries/{entryId}/history")
    public List<PasswordHistory> history(@PathVariable Long entryId) {
        return historyRepository.findByEntryIdOrderByChangedAtDesc(entryId);
    }

    @GetMapping("/policies")
    public List<PasswordGenerationPolicy> policies() {
        return policyRepository.findAll();
    }

    @PostMapping("/policies")
    public PasswordGenerationPolicy createPolicy(@RequestBody PasswordGenerationPolicy policy) {
        return policyRepository.save(policy);
    }

    @GetMapping("/audit")
    public List<AuditLog> audit() {
        return auditLogRepository.findAll();
    }
}
