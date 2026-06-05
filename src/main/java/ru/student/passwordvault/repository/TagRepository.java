package ru.student.passwordvault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.passwordvault.entity.Tag;

public interface TagRepository extends JpaRepository<Tag, Long> {
}
