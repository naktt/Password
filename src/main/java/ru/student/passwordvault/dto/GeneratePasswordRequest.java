package ru.student.passwordvault.dto;

public record GeneratePasswordRequest(
        Integer length,
        Boolean uppercase,
        Boolean lowercase,
        Boolean digits,
        Boolean symbols
) {
}
