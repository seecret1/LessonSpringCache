package com.github.seecret.spring_cache_example.repository;


import com.github.seecret.spring_cache_example.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
