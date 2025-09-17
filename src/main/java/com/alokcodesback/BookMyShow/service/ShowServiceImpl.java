package com.alokcodesback.BookMyShow.service;

import com.alokcodesback.BookMyShow.DTOs.ShowRequestDto;
import com.alokcodesback.BookMyShow.entities.Movie;
import com.alokcodesback.BookMyShow.entities.Screen;
import com.alokcodesback.BookMyShow.entities.Show;
import com.alokcodesback.BookMyShow.entities.Theatre;
import com.alokcodesback.BookMyShow.repositories.MovieRepository;
import com.alokcodesback.BookMyShow.repositories.ScreenRepository;
import com.alokcodesback.BookMyShow.repositories.ShowRepository;
import com.alokcodesback.BookMyShow.repositories.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShowServiceImpl {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private TheatreRepository theatreRepository;


    public List<Show> createMultipleShowRequests(List<ShowRequestDto> showRequestDtos) {
        List<Show> shows  = new ArrayList<>();
        for(ShowRequestDto showRequestDto : showRequestDtos){
            Movie movie = movieRepository.findById(showRequestDto.getMovie().getId())
                    .orElseThrow(()-> new RuntimeException("Movie not found with id :: " +showRequestDto.getMovie().getId()));

            Screen screen = screenRepository.findById(showRequestDto.getScreen().getId())
                    .orElseThrow(()-> new RuntimeException("Screen not found with id :: " + showRequestDto.getScreen().getId()));

            Theatre theatre = theatreRepository.findById(showRequestDto.getTheatre().getId())
                    .orElseThrow(()-> new RuntimeException("Theatre not found with id :: " + showRequestDto.getTheatre().getId()));

            Show show = new Show();
            show.setShowTime(showRequestDto.getShowTime());
            show.setScreen(screen);
            show.setMovie(movie);
            show.setTheatre(theatre);
            shows.add(show);
        }
        List<Show> shows1 = this.showRepository.saveAll(shows);
        return shows1;
    }

    public List<Show> getAllShowInfo() {
        return this.showRepository.findAll();
    }

    public Show getSingleShowInfo(Long showId) {
        return this.showRepository.findById(showId).orElseThrow(()-> new RuntimeException("Show not found with id :: " + showId ));
    }
}
