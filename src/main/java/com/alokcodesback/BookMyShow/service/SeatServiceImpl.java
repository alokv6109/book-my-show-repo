package com.alokcodesback.BookMyShow.service;

import com.alokcodesback.BookMyShow.entities.Seat;
import com.alokcodesback.BookMyShow.entities.enums.AvailibilityStatus;
import com.alokcodesback.BookMyShow.repositories.SeatRepository;
import jakarta.persistence.OptimisticLockException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatServiceImpl {

    @Autowired
    private SeatRepository seatRepository;

    private static final int MAX_RETRIES = 3;

    public List<Seat> createMultipleSeatForScreen(List<Seat> seats) {
//        ;
        System.out.println(seats.get(0).getAvailabilityStatus());
        return this.seatRepository.saveAll(seats);
    }


//    @Transactional
//    public void assignSpot(Long spotId) {
//        ParkingSpot spot = repo.findById(spotId)
//                .orElseThrow(() -> new RuntimeException("Spot not found"));
//
//        if (spot.isOccupied()) {
//            throw new IllegalStateException("Already taken");
//        }
//
//        spot.setOccupied(true); // mark as taken
//        repo.save(spot); // triggers version check
//    }

    @Transactional
    public Seat bookASeat(Long seatId){
        int attempts  =0;
        while(attempts < MAX_RETRIES){
            try {
                Seat seat = seatRepository.findById(seatId)
                        .orElseThrow(()-> new RuntimeException("Seat not exist with id :: " + seatId));

                if(seat.getAvailabilityStatus().equals(AvailibilityStatus.NOT_AVAILABLE)){
                    throw new IllegalStateException("seat with number " + seat.getSeatNumber() +  " id :: "+ seat.getId() + "is Already taken");
                }
                seat.setAvailabilityStatus(AvailibilityStatus.NOT_AVAILABLE);
                seatRepository.save(seat);
                return seat;
            }catch (OptimisticLockException e){
                attempts +=1;
                if (attempts == MAX_RETRIES) {
                    throw new RuntimeException("Failed to assign seat due to concurrent updates");
                }
            }
        }
        return null;
    }


}
