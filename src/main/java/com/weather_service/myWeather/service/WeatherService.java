package com.weather_service.myWeather.service;

import com.weather_service.myWeather.entity.Weather;
import com.weather_service.myWeather.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class WeatherService {

    @Autowired
    private WeatherRepository weatherRepository;

    @Cacheable(value = "weather", key = "#city")
    public String getForcast(String city){
         Optional<Weather> weather = weatherRepository.findByCity(city);
         String forcast = weather.map(Weather:: getForecast).orElse("Not found");
        return forcast;
    }

    public Weather addWeather( Weather weather){
        return weatherRepository.save(weather);
    }

    @CachePut(value = "weather", key = "#city")
    public Weather updateWeather(Weather weather){
        weatherRepository.findByCity(weather.getCity()).ifPresent( w -> {
            w.setForecast(weather.getForecast());
            weatherRepository.save(w);
        });
        return weather;
    }

    @Transactional
    @CacheEvict(value = "weather", key = "#city")
    public void deleteWeather(String city){
        weatherRepository.deleteByCity(city);
        System.out.println("Deleting weather details for city : " + city);
    }
 }
