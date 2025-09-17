package com.alokcodesback.BookMyShow.DTOs;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApiResponse {

    private String message;
    private boolean success;
    private LocalDateTime localDateTime = LocalDateTime.now();
}
