package com.alokcodesback.BookMyShow.repositories;

import com.alokcodesback.BookMyShow.entities.Show;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShowRepository extends JpaRepository<Show, Long> {
}
