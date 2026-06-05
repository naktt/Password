package ru.student.passwordvault.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.student.passwordvault.dto.PasswordEntryRequest;
import ru.student.passwordvault.entity.*;
import ru.student.passwordvault.repository.*;
import ru.student.passwordvault.service.PasswordEntryService;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final UserAccountRepository userRepository;
    private final VaultRepository vaultRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final PasswordGenerationPolicyRepository policyRepository;
    private final AuditLogRepository auditLogRepository;
    private final PasswordEntryRepository entryRepository;
    private final PasswordEntryService entryService;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (entryRepository.count() > 0) {
            return;
        }

        UserAccount user = new UserAccount();
        user.setUsername("admin");
        user.setEmail("admin@vault.local");
        user.setMasterPasswordHash(sha256("admin123"));
        userRepository.save(user);

        Vault vault = new Vault();
        vault.setName("Личное хранилище");
        vault.setOwner(user);
        vaultRepository.save(vault);

        Category work = category("Работа", "#38bdf8");
        Category social = category("Соцсети", "#a78bfa");
        Category finance = category("Финансы", "#4ade80");

        Tag important = tag("important");
        Tag twoFactor = tag("2fa");
        Tag personal = tag("personal");

        policy("Balanced", 16, true, true, true, true);
        policy("Maximum", 24, true, true, true, true);
        policy("PIN", 8, false, false, true, false);

        entryService.create(new PasswordEntryRequest("GitHub", "https://github.com", "student", "G!thub-2026-Safe", vault.getId(), work.getId(), List.of(important.getId(), twoFactor.getId())));
        entryService.create(new PasswordEntryRequest("Gmail", "https://mail.google.com", "student@gmail.com", "Mail#Secure924", vault.getId(), social.getId(), List.of(personal.getId(), twoFactor.getId())));
        entryService.create(new PasswordEntryRequest("Online Bank", "https://bank.example", "student", "Banking!44Secure", vault.getId(), finance.getId(), List.of(important.getId(), twoFactor.getId())));

        AuditLog log = new AuditLog();
        log.setUser(user);
        log.setAction("Initial demo data created");
        auditLogRepository.save(log);
    }

    private Category category(String name, String color) {
        Category category = new Category();
        category.setName(name);
        category.setColor(color);
        return categoryRepository.save(category);
    }

    private Tag tag(String name) {
        Tag tag = new Tag();
        tag.setName(name);
        return tagRepository.save(tag);
    }

    private void policy(String name, int length, boolean upper, boolean lower, boolean digits, boolean symbols) {
        PasswordGenerationPolicy policy = new PasswordGenerationPolicy();
        policy.setName(name);
        policy.setLengthValue(length);
        policy.setUseUppercase(upper);
        policy.setUseLowercase(lower);
        policy.setUseDigits(digits);
        policy.setUseSymbols(symbols);
        policyRepository.save(policy);
    }

    private String sha256(String value) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        return HexFormat.of().formatHex(digest.digest(value.getBytes(StandardCharsets.UTF_8)));
    }
}
