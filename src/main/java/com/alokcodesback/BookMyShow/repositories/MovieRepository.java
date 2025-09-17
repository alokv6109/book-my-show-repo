package com.alokcodesback.BookMyShow.repositories;

import com.alokcodesback.BookMyShow.entities.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
