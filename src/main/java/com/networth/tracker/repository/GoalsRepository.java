package com.networth.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.networth.tracker.entity.Goals;

public interface GoalsRepository
extends JpaRepository<Goals, Long>{

}