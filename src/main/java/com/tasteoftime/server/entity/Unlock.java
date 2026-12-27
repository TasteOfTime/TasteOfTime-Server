package com.tasteoftime.server.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "country")
public class Unlock
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "unlock_uid", length = 255)
    private Long unlockUID;

    @Column(name = "user_id")
    private String userID;

    @Column(name = "country_id")
    private String countryID;

    @Column(name = "unlock_time")
    private LocalDateTime unlockTime;

    protected Unlock() {}

    public Unlock(String userID, String countryID)
    {
        this.userID = userID;
        this.countryID = countryID;
        this.unlockTime = LocalDateTime.now();
    }

    public Long getUnlockUID()
    {
        return unlockUID;
    }

    public String getUserID()
    {
        return userID;
    }

    public String getCountryID()
    {
        return countryID;
    }

    public LocalDateTime getUnlockTime()
    {
        return unlockTime;
    }

    public void setUserID(String userID)
    {
        this.userID = userID;
    }

    public void setCountryID(String countryID)
    {
        this.countryID = countryID;
    }
}
