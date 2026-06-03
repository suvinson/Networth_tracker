package com.networth.tracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import com.networth.tracker.entity.Goals;

public interface GoalsRepository
extends JpaRepository<Goals, Long>{

    List<Goals> findByUsername(String username);

    @Modifying
    @Transactional
    long deleteByUsername(String username);
}