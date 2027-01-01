package com.tasteoftime.server.repository;

import com.tasteoftime.server.entity.Friend;
import com.tasteoftime.server.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FriendRepository extends JpaRepository<Friend, String>
{
    List<Friend> findByFriendIDAndStatus(String friendID, String status);

    boolean existsByUserIDAndFriendID(String userID, String friendID);

    Optional<Friend> findByUserIDAndFriendIDAndStatus(String userID, String friendID, String status);

    List<Friend> findByUserIDAndStatus(String userID, String status);
}
