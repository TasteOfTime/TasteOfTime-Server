package com.tasteoftime.server.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "collection")
public class Collect
{
    @Id
    @Column(name = "collect_uid")
    private String collectUID;

    @Column(name = "user_id")
    private String userID;

    @Column(name = "food_id")
    private String foodID;

    @Column(name = "collect_time")
    private LocalDateTime collectTime;

    protected Collect() {}

    public Collect(String userID, String foodID)
    {
        this.userID = userID;
        this.foodID = foodID;
    }

    @PrePersist
    protected void GenerateCollectUID()
    {
        if (collectUID == null)
        {
            collectUID = UUID.randomUUID().toString();
        }

        if (collectTime == null)
        {
            collectTime = LocalDateTime.now();
        }
    }

    public String getCollectUID()
    {
        return collectUID;
    }

    public String getUserID()
    {
        return userID;
    }

    public String getFoodID()
    {
        return foodID;
    }

    public LocalDateTime getCollectTime()
    {
        return collectTime;
    }
}
