package com.tasteoftime.server.controller;

public class RegisterRequest
{
    private String userID;
    private String password;
    private String nickname;

    public String getUserID()
    {
        return userID;
    }

    public String getPassword()
    {
        return password;
    }

    public String getNickname()
    {
        return nickname;
    }

    public void setUserID(String userID)
    {
        this.userID = userID;
    }

    public void setPassword(String password)
    {
        this.password = password;
    }

    public void setNickname(String nickname)
    {
        this.nickname = nickname;
    }
}
