package com.example.interactivecookbook.repositories;

import com.example.interactivecookbook.modles.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecipeRepository
        extends JpaRepository<Recipe, Long> {
}