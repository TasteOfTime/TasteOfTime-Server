package com.tasteoftime.server.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "timer")
public class Timer
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "timer_uid", length = 255)
    private Long timerUID;

    @Column(name = "user_id", length = 50)
    private String userID;

    @Column(name = "type", length = 45)
    private String type;

    @Column(name = "duration")
    private int duration;

    @Column(name = "start")
    private LocalDateTime start;

    @Column(name = "end")
    private LocalDateTime end;

    protected Timer () {}

    public Timer(String userID, String type, int duration, LocalDateTime start, LocalDateTime end)
    {
        this.userID = userID;
        this.type = type;
        this.duration = duration;
        this.start = start;
        this.end = end;
    }

    public Long GetTimerUID()
    {
        return timerUID;
    }

    public String GetUserID()
    {
        return userID;
    }

    public String GetType()
    {
        return type;
    }

    public int GetDuration()
    {
        return duration;
    }

    public LocalDateTime GetStart()
    {
        return start;
    }

    public LocalDateTime GetEnd()
    {
        return end;
    }
}
