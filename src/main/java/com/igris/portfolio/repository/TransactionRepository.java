package com.igris.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.igris.portfolio.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
