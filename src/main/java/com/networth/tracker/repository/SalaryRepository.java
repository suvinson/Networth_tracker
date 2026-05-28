package com.networth.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.networth.tracker.entity.Salary;

public interface SalaryRepository
extends JpaRepository<Salary, Long>{

}