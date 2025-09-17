package com.alokcodesback.BookMyShow.repositories;

import com.alokcodesback.BookMyShow.entities.Audience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AudienceRepository extends JpaRepository<Audience, Long> {
}
