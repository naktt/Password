package ru.student.passwordvault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.passwordvault.entity.PasswordHistory;

import java.util.List;

public interface PasswordHistoryRepository extends JpaRepository<PasswordHistory, Long> {
    List<PasswordHistory> findByEntryIdOrderByChangedAtDesc(Long entryId);
}
