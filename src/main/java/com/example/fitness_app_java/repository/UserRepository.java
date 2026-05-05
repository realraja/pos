package com.example.fitness_app_java.repository;

import com.example.fitness_app_java.model.Activity;
import com.example.fitness_app_java.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
    User findByEmail(String email);
}
