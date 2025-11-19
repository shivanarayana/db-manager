package com.example.test_manager.data;

import com.example.test_manager.dto.HealthUrl;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HealthUrlRepository extends JpaRepository<HealthUrl, Integer> {
}

