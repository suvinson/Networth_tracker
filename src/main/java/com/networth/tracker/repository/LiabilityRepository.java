package com.networth.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.networth.tracker.entity.Liability;

public interface LiabilityRepository
extends JpaRepository<Liability, Long>{

}