package com.networth.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.networth.tracker.entity.Investment;

public interface InvestmentRepository
extends JpaRepository<Investment, Long> {

}