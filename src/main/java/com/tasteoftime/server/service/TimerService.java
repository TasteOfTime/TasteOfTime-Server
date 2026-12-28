package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.Collect;
import com.tasteoftime.server.entity.Timer;
import com.tasteoftime.server.repository.CollectRepository;
import com.tasteoftime.server.repository.TimerRepository;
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
}
