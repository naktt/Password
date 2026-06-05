package ru.student.passwordvault.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.student.passwordvault.dto.PasswordEntryRequest;
import ru.student.passwordvault.entity.PasswordEntry;
import ru.student.passwordvault.entity.PasswordHistory;
import ru.student.passwordvault.repository.*;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PasswordEntryService {
    private final PasswordEntryRepository entryRepository;
    private final PasswordHistoryRepository historyRepository;
    private final VaultRepository vaultRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final CryptoService cryptoService;
    private final PasswordGeneratorService generatorService;

    public List<PasswordEntry> findAll() {
        return entryRepository.findAll();
    }

    public PasswordEntry findById(Long id) {
        return entryRepository.findById(id).orElseThrow();
    }

    @Transactional
    public PasswordEntry create(PasswordEntryRequest request) {
        PasswordEntry entry = new PasswordEntry();
        fill(entry, request);
        return entryRepository.save(entry);
    }

    @Transactional
    public PasswordEntry update(Long id, PasswordEntryRequest request) {
        PasswordEntry entry = findById(id);
        PasswordHistory history = new PasswordHistory();
        history.setEntry(entry);
        history.setEncryptedOldPassword(entry.getEncryptedPassword());
        historyRepository.save(history);
        fill(entry, request);
        entry.setUpdatedAt(Instant.now());
        return entryRepository.save(entry);
    }

    public void delete(Long id) {
        entryRepository.deleteById(id);
    }

    private void fill(PasswordEntry entry, PasswordEntryRequest request) {
        entry.setTitle(request.title());
        entry.setWebsiteUrl(request.websiteUrl());
        entry.setLogin(request.login());
        entry.setEncryptedPassword(cryptoService.encrypt(request.password()));
        entry.setStrength(generatorService.strength(request.password()));
        entry.setVault(vaultRepository.findById(request.vaultId()).orElseThrow());
        entry.setCategory(categoryRepository.findById(request.categoryId()).orElseThrow());
        entry.setTags(tagRepository.findAllById(request.tagIds() == null ? List.of() : request.tagIds()));
    }
}
