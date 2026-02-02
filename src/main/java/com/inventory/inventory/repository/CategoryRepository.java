package com.inventory.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<com.inventory.inventory.model.Category, Integer>{

    boolean existsByIdAndStatus(Integer id, String status);

    boolean existsByCategoryName(String categoryName);
}
