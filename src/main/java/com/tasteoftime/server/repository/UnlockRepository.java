package com.tasteoftime.server.repository;

import com.tasteoftime.server.entity.Unlock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UnlockRepository extends JpaRepository<Unlock, String>
{
    boolean existsByUserIDAndCountryID(String userID, String countryID);

    List<Unlock> findByUserIDOrderByUnlockUIDAsc(String userID);
}
