package com.tasteoftime.server.controller;

import com.tasteoftime.server.response.TimerRequest;
import com.tasteoftime.server.response.TimerResponse;
import com.tasteoftime.server.service.TimerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/timer")
public class TimerController
{
    private final TimerService timerService;

    public TimerController(TimerService timerService)
    {
        this.timerService = timerService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> SaveTimer(@RequestBody TimerRequest request)
    {
        timerService.SaveTimer(request.getUserID(), request.getType(), request.getDuration(), request.getStart(), request.getEnd());
        return ResponseEntity.ok("타이머 저장 완료");
    }

    @GetMapping("/today/{userID}")
    public ResponseEntity<Long> GetTodayTotalDuration(@PathVariable String userID)
    {
        Long duration = timerService.GetTodayTotalDuration(userID);
        return ResponseEntity.ok(duration);
    }

    @GetMapping("/cooking/{userID}")
    public ResponseEntity<Long> GetCookingDuration(@PathVariable String userID)
    {
        Long duration = timerService.GetCookingDuration(userID);
        return ResponseEntity.ok(duration);
    }

    @GetMapping("/statistics/{userID}")
    public ResponseEntity<TimerResponse> GetStatistics(@PathVariable String userID, @RequestParam String period)
    {
        TimerResponse statistics = timerService.GetStatistics(userID, period);
        return ResponseEntity.ok(statistics);
    }

    @GetMapping("/attendance/{userID}")
    public ResponseEntity<Long> GetAttendanceCount(@PathVariable String userID, @RequestParam String period)
    {
        Long count = timerService.GetAttendanceCount(userID, period);
        return ResponseEntity.ok(count);
    }
}
