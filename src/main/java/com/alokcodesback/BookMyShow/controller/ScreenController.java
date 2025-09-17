package com.alokcodesback.BookMyShow.controller;

import com.alokcodesback.BookMyShow.entities.Screen;
import com.alokcodesback.BookMyShow.service.ScreenServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/screen")
public class ScreenController {

    @Autowired
    private ScreenServiceImpl screenService;

    @PostMapping("/")
    public ResponseEntity<List<Screen>> createMultipleScreens(@RequestBody @Valid List<String> descriptions){
        List<Screen> screens = this.screenService.createMultipleScreens(descriptions);
        return new ResponseEntity<>(screens, HttpStatus.CREATED);
    }
}
