package com.App.WeatherApp.Controller;

import com.App.WeatherApp.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    @Autowired
    WeatherService weatherService;

    @GetMapping("/")
    public String hello(){
        return "hello Payal";
    }

    @GetMapping("/{city}")
    public String homePageShower(@RequestBody String city){
        return weatherService.showCurrentWeather(city);
    }

    //show the current weather


}
