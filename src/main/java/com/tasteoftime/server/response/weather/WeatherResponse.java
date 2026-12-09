package com.tasteoftime.server.response.weather;

public class WeatherResponse
{
    private String name;
    private Weather[] weather;
    private Main main;

    public WeatherResponse() {}

    public String getName()
    {
        return name;
    }

    public Weather[] getWeather()
    {
        return weather;
    }

    public Main getMain()
    {
        return main;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setWeather(Weather[] weather)
    {
        this.weather = weather;
    }

    public void setMain(Main main)
    {
        this.main = main;
    }
}
