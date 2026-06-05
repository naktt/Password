package ru.student.passwordvault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.passwordvault.entity.PasswordEntry;

public interface PasswordEntryRepository extends JpaRepository<PasswordEntry, Long> {
}
