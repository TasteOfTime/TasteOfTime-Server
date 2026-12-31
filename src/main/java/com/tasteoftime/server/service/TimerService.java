package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.Collect;
import com.tasteoftime.server.entity.Timer;
import com.tasteoftime.server.repository.CollectRepository;
import com.tasteoftime.server.repository.TimerRepository;
import com.tasteoftime.server.response.TimerResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class TimerService
{
    private final TimerRepository timerRepository;
    private final CollectRepository collectRepository;

    public TimerService(TimerRepository timerRepository, CollectRepository collectRepository)
    {
        this.timerRepository = timerRepository;
        this.collectRepository = collectRepository;
    }

    public void SaveTimer(String userID, String type, int duration, LocalDateTime start, LocalDateTime end)
    {
        Timer timer = new Timer(userID, type, duration, start, end);
        timerRepository.save(timer);
    }

    public Long GetTodayTotalDuration(String userID)
    {
        LocalDateTime startDay = LocalDate.now().atStartOfDay();
        LocalDateTime next = startDay.plusDays(1);

        return timerRepository.getTodayTotalDuration(userID, startDay, next);
    }

    public Long GetCookingDuration(String userID)
    {
        Collect lastCollect = collectRepository.findFirstByUserIDOrderByCollectTimeDesc(userID);

        if (lastCollect == null)
        {
            return timerRepository.getTotalDuration(userID);
        }

        return timerRepository.getTotalDurationAfterCollect(userID, lastCollect.getCollectTime());
    }

    public TimerResponse GetStatistics(String userID, String period)
    {
        if ("all".equals(period))
        {
            return new TimerResponse(
                    timerRepository.GetTotalDurationByType(userID, "Study"),
                    timerRepository.GetTotalDurationByType(userID, "Read"),
                    timerRepository.GetTotalDurationByType(userID, "Work"),
                    timerRepository.GetTotalDurationByType(userID, "Break")
            );
        }

        LocalDate month = LocalDate.parse(period + "-01");

        LocalDateTime startDate = month.atStartOfDay();
        LocalDateTime endDate = month.plusMonths(1).atStartOfDay();

        return new TimerResponse(
                timerRepository.GetMonthlyDuration(userID, "Study", startDate, endDate),
                timerRepository.GetMonthlyDuration(userID, "Read", startDate, endDate),
                timerRepository.GetMonthlyDuration(userID, "Work", startDate, endDate),
                timerRepository.GetMonthlyDuration(userID, "Break", startDate, endDate)
        );
    }

    public Long GetAttendanceCount(String userID, String period)
    {
        if ("all".equals(period))
        {
            return timerRepository.GetTotalAttendanceCount(userID);
        }

        LocalDate month = LocalDate.parse(period + "-01");

        LocalDateTime startDate = month.atStartOfDay();
        LocalDateTime endDate = month.plusMonths(1).atStartOfDay();

        return timerRepository.GetAttendanceCount(userID, startDate, endDate);
    }
}
