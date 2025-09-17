package com.alokcodesback.BookMyShow.controller;

import com.alokcodesback.BookMyShow.DTOs.ShowRequestDto;
import com.alokcodesback.BookMyShow.entities.City;
import com.alokcodesback.BookMyShow.entities.Show;
import com.alokcodesback.BookMyShow.service.ShowServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/show")
public class ShowController {

    @Autowired
    private ShowServiceImpl showService;

    @PostMapping("/")
    public ResponseEntity<List<Show>> createMultipleShows(@RequestBody List<ShowRequestDto> showRequestDtos){
        List<Show> shows = this.showService.createMultipleShowRequests(showRequestDtos);
        return new ResponseEntity<>(shows, HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<Show>> getAllCitiesData(){
        List<Show> shows = this.showService.getAllShowInfo();
        return new ResponseEntity<>(shows, HttpStatus.OK);
    }

    @GetMapping("/{showId}")
    public ResponseEntity<Show> getSingleShowInfo(@PathVariable @Valid Long showId){
        Show show = this.showService.getSingleShowInfo(showId);
        return new ResponseEntity<>(show, HttpStatus.OK);
    }

}
