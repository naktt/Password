package ru.student.passwordvault.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class PasswordGenerationPolicy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer lengthValue;

    @Column(nullable = false)
    private Boolean useUppercase = true;

    @Column(nullable = false)
    private Boolean useLowercase = true;

    @Column(nullable = false)
    private Boolean useDigits = true;

    @Column(nullable = false)
    private Boolean useSymbols = true;
}
