package ru.student.passwordvault.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class PasswordHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne(optional = false)
    private PasswordEntry entry;

    @Column(nullable = false, length = 2000)
    private String encryptedOldPassword;

    @Column(nullable = false)
    private Instant changedAt = Instant.now();
}
