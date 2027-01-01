package com.tasteoftime.server.repository;

import com.tasteoftime.server.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String>
{
    boolean existsByUserID(String userId);
    Optional<User> findByUserID(String userID);
    List<User> findByNicknameContaining(String nickname);
}