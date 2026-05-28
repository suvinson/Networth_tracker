package com.networth.tracker.repository;

import com.networth.tracker.entity.BankBalance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankBalanceRepository extends JpaRepository<BankBalance, Long> {
}