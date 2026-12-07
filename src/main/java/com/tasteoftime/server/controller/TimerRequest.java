package com.tasteoftime.server.controller;

import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

public class TimerRequest
{
    private String userID;
    private String type;
    private int duration;
    private LocalDateTime start;
    private LocalDateTime end;

    public String getUserID()
    {
        return userID;
    }

    public String getType()
    {
        return type;
    }

    public int getDuration()
    {
        return duration;
    }

    public LocalDateTime getStart()
    {
        return start;
    }

    public LocalDateTime getEnd()
    {
        return end;
    }

    public void setUserID(String userID)
    {
        this.userID = userID;
    }

    public void setType(String type)
    {
        this.type = type;
    }

    public void setDuration(int duration)
    {
        this.duration = duration;
    }

    public void setStart(LocalDateTime start)
    {
        this.start = start;
    }

    public void setEnd(LocalDateTime end)
    {
        this.end = end;
    }
}
