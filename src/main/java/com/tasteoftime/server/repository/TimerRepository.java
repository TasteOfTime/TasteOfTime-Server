package com.tasteoftime.server.repository;

import com.tasteoftime.server.entity.Timer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface TimerRepository extends JpaRepository<Timer, Long>
{
    @Query("""
            SELECT COALESCE(SUM(t.duration), 0)
            FROM Timer t
            WHERE t.userID = :userID
            AND t.start >= :startOfDay
            AND t.start < :nextDay
            AND t.type <> 'Break'
            """)

    Long getTodayTotalDuration(String userID, LocalDateTime startOfDay, LocalDateTime nextDay);
}
