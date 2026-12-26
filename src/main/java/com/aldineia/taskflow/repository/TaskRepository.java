package com.aldineia.taskflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aldineia.taskflow.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}