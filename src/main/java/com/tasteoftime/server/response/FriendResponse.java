package com.tasteoftime.server.response;

public class FriendResponse
{
    private String userID;
    private String nickname;
    private String profile;

    public FriendResponse(String userID, String nickname, String profile)
    {
        this.userID = userID;
        this.nickname = nickname;
        this.profile = profile;
    }

    public String getUserID()
    {
        return userID;
    }

    public String getNickname()
    {
        return nickname;
    }

    public String getProfile()
    {
        return profile;
    }
}
