package com.example.eventmanagement.Repository;

import com.example.eventmanagement.Entity.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewsRepository extends JpaRepository<Reviews, Integer> {
}
