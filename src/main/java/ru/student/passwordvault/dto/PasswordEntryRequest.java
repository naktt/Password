package ru.student.passwordvault.dto;

import java.util.List;

public record PasswordEntryRequest(
        String title,
        String websiteUrl,
        String login,
        String password,
        Long vaultId,
        Long categoryId,
        List<Long> tagIds
) {
}
