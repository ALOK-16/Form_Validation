package com.example.formvalidation.repository;

import com.example.formvalidation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {
}
