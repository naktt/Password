package ru.student.passwordvault.dto;

import ru.student.passwordvault.model.PasswordStrength;

public record GeneratedPasswordResponse(String password, PasswordStrength strength) {
}
