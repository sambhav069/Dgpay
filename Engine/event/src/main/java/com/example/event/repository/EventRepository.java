package com.example.event.repository;

import com.example.event.model.event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<event, Long> {
}
