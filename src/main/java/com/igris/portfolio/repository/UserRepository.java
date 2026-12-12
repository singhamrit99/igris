package com.igris.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.igris.portfolio.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}
