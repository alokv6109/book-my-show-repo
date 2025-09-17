package com.alokcodesback.BookMyShow.service;

import com.alokcodesback.BookMyShow.entities.*;
import com.alokcodesback.BookMyShow.entities.enums.BookingStatus;
import com.alokcodesback.BookMyShow.repositories.BookingRepository;
import com.alokcodesback.BookMyShow.repositories.ShowRepository;
import com.alokcodesback.BookMyShow.repositories.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingServiceImpl {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private SeatServiceImpl seatService;

    @Autowired
    private ShowRepository showRepository;

    public Booking createBookingWithDetails(Booking booking) {
        User user = this.usersRepository.findById(booking.getBookingUser().getId())
                .orElseThrow(()-> new RuntimeException("User does not exist with id :: " + booking.getBookingUser().getId()));
        Show show = this.showRepository.findById(booking.getShow().getId())
                .orElseThrow(()-> new RuntimeException("Show does not exist with id :: "+ booking.getShow().getId()));

        Double baseFare = 0.0;

        for(Audience audience : booking.getAudiences()){
            //for each audience : seat you will mark as NA  - optimistic locking procedure with 3 retries
            Seat seat = seatService.bookASeat(audience.getSeat().getId());
            if (seat instanceof GoldSeat) {
                // gold logic
                baseFare += ((GoldSeat) seat).getBaseFare();
            } else if (seat instanceof SilverSeat) {
                // silver logic
                baseFare += ((SilverSeat) seat).getBaseFare();
            }
            audience.setSeat(seat);
        }
        Booking booking1 = new Booking();
        booking1.setBookingUser(user);
        booking1.setShow(show);
        booking1.setAudiences(booking.getAudiences());
        booking1.setBookingStatus(BookingStatus.IN_PROGRESS);
        booking1.setFinalFare(baseFare);
        return bookingRepository.save(booking1);
    }
}
