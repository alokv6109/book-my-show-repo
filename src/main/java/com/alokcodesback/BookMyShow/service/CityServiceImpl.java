package com.alokcodesback.BookMyShow.service;

import com.alokcodesback.BookMyShow.entities.City;
import com.alokcodesback.BookMyShow.repositories.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CityServiceImpl {

    @Autowired
    private CityRepository cityRepository;

    public List<City> createNewCities(List<String> cities) {
        List<City> cities1 = new ArrayList<>();
        for(String name : cities){
            City city = new City();
            city.setName(name);
            cities1.add(city);
        }

        List<City> cities2 = cityRepository.saveAll(cities1);
        return cities2;
    }

    public List<City> getAllCitiesInfo() {
        List<City> all = this.cityRepository.findAll();
        return all;
    }

    public City getSingleCityInfo(Long cityId) {
        City city= this.cityRepository.findById(cityId).orElseThrow(()-> new RuntimeException("No city found with id :: "+ cityId));
        return city;
    }
}
