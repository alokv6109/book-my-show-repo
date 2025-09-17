package com.alokcodesback.BookMyShow.service;

import com.alokcodesback.BookMyShow.DTOs.MoviesCreateDto;
import com.alokcodesback.BookMyShow.entities.Movie;
import com.alokcodesback.BookMyShow.repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieServiceImpl {

    @Autowired
    private MovieRepository movieRepository;

    public List<Movie> createMultiple(List<MoviesCreateDto> moviesCreateDtos) {
        List<Movie> movies = new ArrayList<>();
        for(MoviesCreateDto moviesCreateDto : moviesCreateDtos){
            Movie movie = new Movie();
            movie.setName(moviesCreateDto.getName());
            movie.setResolution(moviesCreateDto.getResolution());
            movie.setDurationMinutes(moviesCreateDto.getDurationMinutes());
            movies.add(movie);
        }

        List<Movie> movies1 = this.movieRepository.saveAll(movies);
        return movies1;
    }
}
