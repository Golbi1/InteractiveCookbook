package com.example.interactivecookbook.repositories;

import com.example.interactivecookbook.modles.Element;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ElementRepository
        extends JpaRepository<Element, Long> {
}