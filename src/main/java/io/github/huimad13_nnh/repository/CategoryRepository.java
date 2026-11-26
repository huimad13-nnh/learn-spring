package io.github.huimad13_nnh.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import io.github.huimad13_nnh.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
	Page<Category> findByNameContaining(String keyword, Pageable page);
}
