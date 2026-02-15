package com.prodigy.task2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.prodigy.task2.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}