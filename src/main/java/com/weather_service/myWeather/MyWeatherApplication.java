package com.weather_service.myWeather;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class MyWeatherApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyWeatherApplication.class, args);
	}

}
