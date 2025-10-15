package com.App.WeatherApp.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    @Value("$weather.api.key")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();


    public String showCurrentWeather(String city) {
        //api fetch
        String url = "https://api.openweathermap.org/data/2.5/weather?c="
                + city + "&appid=" + apiKey + "&units=metric";

        // https://api.openweathermap.org/data/2.5/weather

        //this actually returns the API Response in JSON format
        return restTemplate.getForObject(url, String.class);
    }
}
