package ru.student.passwordvault.service;

import org.springframework.stereotype.Service;
import ru.student.passwordvault.dto.GeneratePasswordRequest;
import ru.student.passwordvault.dto.GeneratedPasswordResponse;
import ru.student.passwordvault.model.PasswordStrength;

import java.security.SecureRandom;

@Service
public class PasswordGeneratorService {
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{};:,.?";

    private final SecureRandom random = new SecureRandom();

    public GeneratedPasswordResponse generate(GeneratePasswordRequest request) {
        int length = request.length() == null ? 16 : Math.max(8, Math.min(request.length(), 64));
        String alphabet = "";
        if (Boolean.TRUE.equals(request.uppercase())) {
            alphabet += UPPER;
        }
        if (!Boolean.FALSE.equals(request.lowercase())) {
            alphabet += LOWER;
        }
        if (!Boolean.FALSE.equals(request.digits())) {
            alphabet += DIGITS;
        }
        if (!Boolean.FALSE.equals(request.symbols())) {
            alphabet += SYMBOLS;
        }
        if (alphabet.isEmpty()) {
            alphabet = LOWER + DIGITS;
        }

        StringBuilder password = new StringBuilder();
        for (int i = 0; i < length; i++) {
            password.append(alphabet.charAt(random.nextInt(alphabet.length())));
        }

        return new GeneratedPasswordResponse(password.toString(), strength(password.toString()));
    }

    public PasswordStrength strength(String password) {
        int score = 0;
        if (password.length() >= 12) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*\\d.*")) score++;
        if (password.matches(".*[^A-Za-z0-9].*")) score++;
        if (score >= 4) return PasswordStrength.STRONG;
        if (score >= 3) return PasswordStrength.MEDIUM;
        return PasswordStrength.WEAK;
    }
}
