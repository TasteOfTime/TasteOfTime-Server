package com.tasteoftime.server.response;

public class CollectRequest
{
    private String userID;
    private String foodID;

    public String getUserID()
    {
        return userID;
    }

    public void setUserID(String userID)
    {
        this.userID = userID;
    }

    public String getFoodID()
    {
        return foodID;
    }

    public void setFoodID(String foodID)
    {
        this.foodID = foodID;
    }
}
