package ru.student.passwordvault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.passwordvault.entity.Vault;

public interface VaultRepository extends JpaRepository<Vault, Long> {
}
