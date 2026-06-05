package ru.student.passwordvault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.student.passwordvault.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
