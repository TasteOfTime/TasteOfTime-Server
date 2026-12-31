package com.tasteoftime.server.response;

public class TimerResponse
{
    private Long study;
    private Long read;
    private Long work;
    private Long breakTime;

    public TimerResponse(Long study, Long read, Long work, Long breakTime)
    {
        this.study = study;
        this.read = read;
        this.work = work;
        this.breakTime = breakTime;
    }

    public Long getStudy()
    {
        return study;
    }

    public Long getRead()
    {
        return read;
    }

    public Long getWork()
    {
        return work;
    }

    public Long getBreakTime()
    {
        return breakTime;
    }
}
