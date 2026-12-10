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

    public WeatherData getWeather(double lat, double lon)
    {
        WeatherResponse response = restClient.get().uri(uriBuilder -> uriBuilder
                .path("/weather")
                .queryParam("lat", lat)
                .queryParam("lon", lon)
                .queryParam("appid", apiKey)
                .queryParam("units", "metric")
                .queryParam("lang", "kr")
                .build()).retrieve().body(WeatherResponse.class);

        return new WeatherData(setWeatherType(response.getWeather()[0].getMain()), Math.round(response.getMain().getTemp()));
    }

    private String setWeatherType(String weather)
    {
        switch (weather)
        {
            case "Drizzle":
                return "Rain";

            case "Mist":
                return "Fog";

            case "Smoke":
            case "Dust":
            case "Ash":
                return "Sand";

            case "Haze":
                return "Clouds";

            case "Tornado":
                return "Squall";

            default:
                return weather;
        }
    }
}
