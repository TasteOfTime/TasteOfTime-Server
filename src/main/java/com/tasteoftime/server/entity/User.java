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

    @Column(name = "latitude")
    private double latitude;

    @Column(name = "longitude")
    private double longitude;

    @Column(name = "cooking_food")
    private String foodID;

    @Column(name = "profile")
    private String profile;

    protected User() { }

    public User(String userID, String password, String nickname, double latitude, double longitude)
    {
        this.userID = userID;
        this.password = password;
        this.nickname = nickname;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String GetUserID()
    {
        return userID;
    }

    public String GetPassword()
    {
        return password;
    }

    public String GetNickname()
    {
        return nickname;
    }

    public double GetLatitude()
    {
        return latitude;
    }

    public double GetLongitude()
    {
        return longitude;
    }

    public String GetFoodID()
    {
        return foodID;
    }

    public String GetProfile()
    {
        return profile;
    }

    public void SetNickname(String nickname)
    {
        this.nickname = nickname;
    }

    public void SetLatitude(double latitude)
    {
        this.latitude = latitude;
    }

    public void SetLongitude(double longitude)
    {
        this.longitude = longitude;
    }

    public void SetFoodID(String foodID)
    {
        this.foodID = foodID;
    }

    public void SetProfile(String profile)
    {
        this.profile = profile;
    }
}
