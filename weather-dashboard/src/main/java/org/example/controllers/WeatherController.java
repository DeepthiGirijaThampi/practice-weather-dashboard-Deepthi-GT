package org.example.controllers;

import org.example.models.WeatherResponse;
import org.example.services.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class WeatherController {


    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/api/weather")
    public Map<String,Object> getWeather(@RequestParam String city){

        WeatherResponse wr = weatherService.getWeatherData(city);
        String description = (wr.getWeather() != null && !wr.getWeather().isEmpty())
                ?wr.getWeather().get(0).getDescription() : "N/A";
        Map<String,Object> result = new LinkedHashMap<>();
        result.put("city",wr.getName());
        result.put("temperature",wr.getMain().getTemp());
        result.put("humidity",wr.getMain().getHumidity());
        result.put("description",description);
        return result;

    }
}
