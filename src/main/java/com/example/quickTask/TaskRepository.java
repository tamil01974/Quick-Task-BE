package com.example.quickTask;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // Custom filter method
    List<Task> findByPriority(String priority);
}