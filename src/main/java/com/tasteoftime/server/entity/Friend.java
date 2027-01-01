package com.tasteoftime.server.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "friend")
public class Friend
{
    @Id
    @Column(name = "friend_uid")
    private String friendUID;

    @Column(name = "user_id")
    private String userID;

    @Column(name = "friend_id")
    private String friendID;

    @Column(name = "status")
    private String status;

    protected Friend() {}

    public Friend(String userID, String friendID)
    {
        this.friendUID = UUID.randomUUID().toString();
        this.userID = userID;
        this.friendID = friendID;
        this.status = "PENDING";
    }

    public String getFriendUID()
    {
        return friendUID;
    }

    public String getUserID()
    {
        return userID;
    }

    public String getFriendID()
    {
        return friendID;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }
}
