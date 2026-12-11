package com.tasteoftime.server.response;

public class LoginResponse
{
    private String userID;
    private String nickname;
    private String token;

    public LoginResponse(String userID, String nickname, String token)
    {
        this.userID = userID;
        this.nickname = nickname;
        this.token = token;
    }

    public String getUserID()
    {
        return userID;
    }

    public String getNickname()
    {
        return nickname;
    }

    public String getToken()
    {
        return token;
    }
}
