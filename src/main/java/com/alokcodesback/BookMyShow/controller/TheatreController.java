package com.alokcodesback.BookMyShow.controller;

import com.alokcodesback.BookMyShow.DTOs.TheatreDto;
import com.alokcodesback.BookMyShow.entities.Theatre;
import com.alokcodesback.BookMyShow.service.TheatreServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/theatre")
public class TheatreController {

    @Autowired
    private TheatreServiceImpl theatreService;

    @PostMapping("/")
    private ResponseEntity<Theatre> createTheatre(@Valid @RequestBody TheatreDto theatre){
        Theatre theatre1 = theatreService.create(theatre);
        return new ResponseEntity<>(theatre1, HttpStatus.CREATED);
    }
}
