package com.networth.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;

import com.networth.tracker.entity.Investment;

public interface InvestmentRepository
extends JpaRepository<Investment, Long> {

    List<Investment> findByUsername(String username);

    @Modifying
    @Transactional
    void deleteByUsername(String username);
}