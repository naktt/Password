package ru.student.passwordvault.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class CryptoService {
    private final byte[] key;

    public CryptoService(@Value("${app.crypto-key}") String key) {
        this.key = key.getBytes(StandardCharsets.UTF_8);
    }

    public String encrypt(String plain) {
        byte[] input = plain.getBytes(StandardCharsets.UTF_8);
        byte[] output = new byte[input.length];
        for (int i = 0; i < input.length; i++) {
            output[i] = (byte) (input[i] ^ key[i % key.length]);
        }
        return Base64.getEncoder().encodeToString(output);
    }

    public String decrypt(String encrypted) {
        byte[] input = Base64.getDecoder().decode(encrypted);
        byte[] output = new byte[input.length];
        for (int i = 0; i < input.length; i++) {
            output[i] = (byte) (input[i] ^ key[i % key.length]);
        }
        return new String(output, StandardCharsets.UTF_8);
    }
}
