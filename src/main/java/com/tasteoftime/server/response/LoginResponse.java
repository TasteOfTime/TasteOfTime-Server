package com.tasteoftime.server.response;

public class LoginResponse
{
    private String userID;
    private String nickname;

    public LoginResponse(String userID, String nickname)
    {
        this.userID = userID;
        this.nickname = nickname;
    }

    public String getUserID()
    {
        return userID;
    }

    public String getNickname()
    {
        return nickname;
    }
}
