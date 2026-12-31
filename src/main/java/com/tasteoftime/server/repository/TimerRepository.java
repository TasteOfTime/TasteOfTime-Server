package com.tasteoftime.server.repository;

import com.tasteoftime.server.entity.Timer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    Long getTodayTotalDuration(@Param("userID") String userID, @Param("startOfDay") LocalDateTime startOfDay, @Param("nextDay") LocalDateTime nextDay);

    @Query("""
            SELECT COALESCE(SUM(t.duration), 0)
            FROM Timer t
            WHERE t.userID = :userID
            AND t.start > :collectTime
            AND t.type <> 'Break'
            """)

    Long getTotalDurationAfterCollect(@Param("userID") String userID, @Param("collectTime") LocalDateTime collectTime);

    @Query("""
            SELECT COALESCE(SUM(t.duration), 0)
            FROM Timer t
            WHERE t.userID = :userID
            AND t.type <> 'Break'
            """)

    Long getTotalDuration(@Param("userID") String userID);

    @Query("""
            SELECT COALESCE(SUM(t.duration), 0)
            FROM Timer t
            WHERE t.userID = :userID
            AND t.type = :type
            AND t.start >= :startDate
            AND t.start < :endDate
            """)

    Long GetMonthlyDuration(@Param("userID") String userID, @Param("type") String type, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("""
            SELECT COALESCE(SUM(t.duration), 0)
            FROM Timer t
            WHERE t.userID = :userID
            AND t.type = :type
            """)

    Long GetTotalDurationByType(@Param("userID") String userID, @Param("type") String type);

    @Query(value = """
            SELECT COUNT(DISTINCT DATE(t.start))
            FROM timer t
            WHERE t.user_id = :userID
            AND t.start >= :startDate
            AND t.start < :endDate
            AND t.type IN ('Study', 'Read', 'Work')
            """, nativeQuery = true)

    Long GetAttendanceCount(@Param("userID") String userID, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query(value = """
            SELECT COUNT(DISTINCT DATE(t.start))
            FROM timer t
            WHERE t.user_id = :userID
            AND t.type IN ('Study', 'Read', 'Work')
            """, nativeQuery = true)

    Long GetTotalAttendanceCount(@Param("userID") String userID);
}
