package com.tasteoftime.server.entity;

public class WeatherData
{
    private String weather;
    private double temperature;

    public WeatherData(String weather, double temperature)
    {
        this.weather = weather;
        this.temperature = temperature;
    }

    public String getWeather()
    {
        return weather;
    }

    public double getTemperature()
    {
        return temperature;
    }

    public void setWeather(String weather)
    {
        this.weather = weather;
    }

    public void setTemperature(double temperature)
    {
        this.temperature = temperature;
    }
}
