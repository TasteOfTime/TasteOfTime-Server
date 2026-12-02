package com.tasteoftime.server.repository;

import com.tasteoftime.server.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String>
{
    boolean existsByUserID(String userId);
}