package com.alokcodesback.BookMyShow.repositories;

import com.alokcodesback.BookMyShow.entities.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat, Long> {
}
