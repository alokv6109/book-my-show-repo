package com.alokcodesback.BookMyShow.controller;

import com.alokcodesback.BookMyShow.entities.City;
import com.alokcodesback.BookMyShow.service.CityServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/city")
public class CityController {

    @Autowired
    private CityServiceImpl cityService;

    @PostMapping("/")
    public ResponseEntity<List<City>> createCities(@RequestBody List<String> cities){
        List<City> cities1 = cityService.createNewCities(cities);
        return new ResponseEntity<>(cities1, HttpStatus.CREATED);
    }

    @GetMapping("/")
    public ResponseEntity<List<City>> getAllCitiesData(){
        List<City> cities = this.cityService.getAllCitiesInfo();
        return new ResponseEntity<>(cities, HttpStatus.OK);
    }

    @GetMapping("/{cityId}")
    public ResponseEntity<City> getAllCitiesData(@PathVariable @Valid Long cityId){
        City cities = this.cityService.getSingleCityInfo(cityId);
        return new ResponseEntity<>(cities, HttpStatus.OK);
    }
}
