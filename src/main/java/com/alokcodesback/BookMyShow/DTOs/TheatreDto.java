package com.alokcodesback.BookMyShow.DTOs;

import com.alokcodesback.BookMyShow.entities.City;
import com.alokcodesback.BookMyShow.entities.Location;
import lombok.Data;

@Data
public class TheatreDto {
    private String name;
    private Location location; // lets for the time being take it as  a string

    private City city;

}
