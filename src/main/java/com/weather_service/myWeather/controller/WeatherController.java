package com.weather_service.myWeather.controller;


import com.weather_service.myWeather.entity.Weather;
import com.weather_service.myWeather.service.CacheInspectionService;
import com.weather_service.myWeather.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather-service")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @Autowired
    CacheInspectionService cacheInspectionService;

    @GetMapping("/{city}")
    public String getCityWeather(@PathVariable String city){
        String forcast = weatherService.getForcast(city);
        return forcast;
    }

    @PostMapping
    public Weather addWeather(@RequestBody Weather weather){
        return weatherService.addWeather(weather);
    }

    @PutMapping
    public Weather updateWeather(@RequestBody Weather weather){
        return weatherService.updateWeather(weather);
    }

    @DeleteMapping("/{city}")
    public void deleteWeather(@PathVariable String city){
        weatherService.deleteWeather(city);
    }

    @GetMapping("/cacheData")
    public void getCacheDate() {
        cacheInspectionService.printCacheContents("weather");
    }
}
