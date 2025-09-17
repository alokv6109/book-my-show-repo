package com.alokcodesback.BookMyShow.repositories;

import com.alokcodesback.BookMyShow.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<User, Long> {
}
