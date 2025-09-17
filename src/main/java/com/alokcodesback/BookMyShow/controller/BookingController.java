package com.alokcodesback.BookMyShow.controller;

import com.alokcodesback.BookMyShow.entities.Booking;
import com.alokcodesback.BookMyShow.service.BookingServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {

    @Autowired
    private BookingServiceImpl bookingService;

    @PostMapping("/")
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking){
        Booking booking1 = this.bookingService.createBookingWithDetails(booking);
        return new ResponseEntity<>(booking1, HttpStatus.CREATED);
    }


}
