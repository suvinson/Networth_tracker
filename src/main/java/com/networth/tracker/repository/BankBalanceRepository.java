package com.networth.tracker.repository;

import com.networth.tracker.entity.BankBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;

public interface BankBalanceRepository
extends JpaRepository<BankBalance, Long> {

    List<BankBalance> findByUsername(String username);

    @Modifying
    @Transactional
    long deleteByUsername(String username);
}