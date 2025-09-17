package com.alokcodesback.BookMyShow.controller;

import com.alokcodesback.BookMyShow.DTOs.MoviesCreateDto;
import com.alokcodesback.BookMyShow.entities.Movie;
import com.alokcodesback.BookMyShow.service.MovieServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movie")
public class MovieController {

    @Autowired
    private MovieServiceImpl movieService;

    @PostMapping("/")
    public ResponseEntity<List<Movie>> createMultipleMovies(@RequestBody List<MoviesCreateDto> moviesCreateDtos){
        List<Movie> movies = this.movieService.createMultiple(moviesCreateDtos);
        return new ResponseEntity<>(movies, HttpStatus.CREATED);
    }
}
