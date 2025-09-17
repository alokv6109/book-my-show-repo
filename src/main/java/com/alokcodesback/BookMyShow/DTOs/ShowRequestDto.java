package com.alokcodesback.BookMyShow.DTOs;

import com.alokcodesback.BookMyShow.entities.Movie;
import com.alokcodesback.BookMyShow.entities.Screen;
import com.alokcodesback.BookMyShow.entities.Theatre;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ShowRequestDto {


    private Movie movie;

    private Screen screen;

    private Theatre theatre;


    private LocalDateTime showTime;
}
