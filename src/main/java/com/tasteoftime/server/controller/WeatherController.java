package com.tasteoftime.server.controller;

import com.tasteoftime.server.entity.User;
import com.tasteoftime.server.entity.WeatherData;
import com.tasteoftime.server.repository.UserRepository;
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
    private final UserRepository userRepository;

    public WeatherController(WeatherService weatherService, UserRepository userRepository)
    {
        this.weatherService = weatherService;
        this.userRepository = userRepository;
    }

    @GetMapping("/{userID}")
    public WeatherData getWeather(@PathVariable String userID)
    {
        User user = userRepository.findByUserID(userID).orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        return weatherService.getWeather(user.GetLatitude(), user.GetLongitude());
    }
}
