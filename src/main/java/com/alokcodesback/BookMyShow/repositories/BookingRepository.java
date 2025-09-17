package com.alokcodesback.BookMyShow.repositories;

import com.alokcodesback.BookMyShow.entities.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
