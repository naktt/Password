package ru.student.passwordvault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.passwordvault.entity.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
}
