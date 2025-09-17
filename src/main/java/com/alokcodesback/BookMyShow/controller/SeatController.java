package com.alokcodesback.BookMyShow.controller;

import com.alokcodesback.BookMyShow.entities.Seat;
import com.alokcodesback.BookMyShow.service.SeatServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/seat")
public class SeatController {

    @Autowired
    private SeatServiceImpl seatService;

    @PostMapping("/")
    public ResponseEntity<List<Seat>> createMultipleSeatsForAScreen(@RequestBody List<Seat> seats){
        List<Seat> seats1 = this.seatService.createMultipleSeatForScreen(seats);
        return new ResponseEntity<>(seats1, HttpStatus.CREATED);
    }
}
