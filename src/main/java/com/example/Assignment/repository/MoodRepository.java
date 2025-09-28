package com.example.Assignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Assignment.entity.MoodTracker;

public interface MoodRepository extends JpaRepository<MoodTracker, Long> {

}
