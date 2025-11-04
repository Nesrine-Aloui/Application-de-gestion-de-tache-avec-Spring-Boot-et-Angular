package com.example.task_SpringBoot.repositories;

import com.example.task_SpringBoot.entites.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findAllByTitleContaining(String title);
    List<Task> findByUserId(Long userId);

}
