package com.alokcodesback.BookMyShow.DTOs;

import com.alokcodesback.BookMyShow.entities.enums.Resolution;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class MoviesCreateDto {

    private String name;

    @Enumerated(EnumType.STRING)
    private Resolution resolution;

    private int durationMinutes;
}
