package com.alokcodesback.BookMyShow.service;

import com.alokcodesback.BookMyShow.entities.Screen;
import com.alokcodesback.BookMyShow.repositories.ScreenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ScreenServiceImpl {

    @Autowired
    private ScreenRepository screenRepository;

    public List<Screen> createMultipleScreens(List<String> descriptions) {
        List<Screen> screens = new ArrayList<>();
        for(String description : descriptions){
            Screen screen = new Screen();
            screen.setDescription(description);
            screens.add(screen);
        }

        List<Screen> screens1 = screenRepository.saveAll(screens);
        return screens1;
    }
}
