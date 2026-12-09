package com.tasteoftime.server.controller;

import com.tasteoftime.server.entity.WeatherData;
import com.tasteoftime.server.response.weather.WeatherResponse;
import com.tasteoftime.server.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
public class WeatherController
{
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService)
    {
        this.weatherService = weatherService;
    }

    @GetMapping("/{city}")
    public WeatherData getWeather(@PathVariable String city)
    {
        return weatherService.getWeather(city);
    }
}
