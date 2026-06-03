package com.networth.tracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import com.networth.tracker.entity.Liability;

public interface LiabilityRepository
extends JpaRepository<Liability, Long>{

    List<Liability> findByUsername(String username);

    @Modifying
    @Transactional
    long deleteByUsername(String username);
}