package com.tasteoftime.server.response;

public class CollectRequest
{
    private String userID;
    private String foodID;
    private String nextCountryID;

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

    public String getNextCountryID()
    {
        return nextCountryID;
    }

    public void setNextCountryID(String nextCountryID)
    {
        this.nextCountryID = nextCountryID;
    }
}
