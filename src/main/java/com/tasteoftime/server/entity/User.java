package com.tasteoftime.server.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user")
public class User
{
    @Id
    @Column(name = "user_id", length = 50)
    private String userID;

    @Column(name = "password", length = 255)
    private String password;

    @Column(name = "nickname", length = 30)
    private String nickname;

    protected User() { }

    public User(String userID, String password, String nickname)
    {
        this.userID = userID;
        this.password = password;
        this.nickname = nickname;
    }

    public String GetPassword()
    {
        return password;
    }
}
