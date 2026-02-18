package org.example.services;

import org.example.models.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    private final RestTemplate restTemplate = new RestTemplate();
    @Value("${weather.api.key}")
    String apiKey ;
    public WeatherResponse getWeatherData(String city) {

        String url = "https://api.openweathermap.org/data/2.5/weather?q={city}&appid={apiKey}&units=metric";
        return restTemplate.getForObject(url, WeatherResponse.class, city, apiKey);
    }

}
