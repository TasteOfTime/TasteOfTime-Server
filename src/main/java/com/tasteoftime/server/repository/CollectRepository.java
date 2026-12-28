package com.tasteoftime.server.repository;

import com.tasteoftime.server.entity.Collect;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CollectRepository extends JpaRepository<Collect, String>
{
    boolean existsByUserIDAndFoodID(String userID, String foodID);

    List<Collect> findByUserID(String userID);

    long countByUserID(String userID);

    Collect findFirstByUserIDOrderByCollectTimeDesc(String userID);
}
