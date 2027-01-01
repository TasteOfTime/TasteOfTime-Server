package com.tasteoftime.server.response;

public class FriendResponse
{
    private String userID;
    private String nickname;

    public FriendResponse(String userID, String nickname)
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
