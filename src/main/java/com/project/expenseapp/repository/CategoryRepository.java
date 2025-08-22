package com.project.expenseapp.repository;

import com.project.expenseapp.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository  extends JpaRepository<CategoryEntity,Long> {

    Optional<CategoryEntity> findByUserIdAndCategoryId(Long id,String categoryId);
    boolean existsByNameAndUserId(String name,Long userId);
}
