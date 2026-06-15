package com.facilization.conference_demo.repositories;

import com.facilization.conference_demo.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

}