package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.WeatherData;
import com.tasteoftime.server.response.weather.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService
{
    @Value("${openweather.api.key}")
    private String apiKey;

    private final RestClient restClient;

    public WeatherService()
    {
        this.restClient = RestClient.builder().baseUrl("https://api.openweathermap.org/data/2.5").build();
    }

    public WeatherData getWeather(String city)
    {
        WeatherResponse response = restClient.get().uri(uriBuilder -> uriBuilder
                .path("/weather")
                .queryParam("q", city)
                .queryParam("appid", apiKey)
                .queryParam("units", "metric")
                .queryParam("lang", "kr")
                .build()).retrieve().body(WeatherResponse.class);

        return new WeatherData(response.getWeather()[0].getMain(), response.getMain().getTemp());
    }
}
