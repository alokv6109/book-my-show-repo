package com.alokcodesback.BookMyShow.service;

import com.alokcodesback.BookMyShow.DTOs.TheatreDto;
import com.alokcodesback.BookMyShow.entities.City;
import com.alokcodesback.BookMyShow.entities.Location;
import com.alokcodesback.BookMyShow.entities.Theatre;
import com.alokcodesback.BookMyShow.repositories.CityRepository;
import com.alokcodesback.BookMyShow.repositories.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TheatreServiceImpl {
    
    @Autowired
    private TheatreRepository theatreRepository;

    @Autowired
    private CityRepository cityRepository;

    public Theatre create(TheatreDto theatre) {
        System.out.println(theatre.getCity().getId());
        City city = cityRepository.findById(theatre.getCity().getId()).orElseThrow(()-> new RuntimeException("City not found with id :: " + theatre.getCity().getId()));
        Theatre theatre1 = new Theatre();
        theatre1.setCity(city);
        theatre1.setLocation(theatre.getLocation());
        theatre1.setName(theatre.getName());

        Theatre save = theatreRepository.save(theatre1);
        return save;
    }
}
