package com.tasteoftime.server.response;

public class RegisterRequest
{
    private String userID;
    private String password;
    private String nickname;
    private double latitude;
    private double longitude;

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

    public double getLatitude()
    {
        return latitude;
    }

    public double getLongitude()
    {
        return longitude;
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
