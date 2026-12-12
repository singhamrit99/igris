package com.igris.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.igris.portfolio.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Integer> {
}
