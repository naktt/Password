package ru.student.passwordvault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.passwordvault.entity.PasswordGenerationPolicy;

public interface PasswordGenerationPolicyRepository extends JpaRepository<PasswordGenerationPolicy, Long> {
}
