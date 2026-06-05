package ru.student.passwordvault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.passwordvault.entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}
