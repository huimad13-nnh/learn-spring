package io.github.huimad13_nnh.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import io.github.huimad13_nnh.entity.Category;

public interface CategoryService {
	long count();

	Page<Category> findAll(Pageable pageable);

	Page<Category> findByNameContaining(String keyword, Pageable page);
}
