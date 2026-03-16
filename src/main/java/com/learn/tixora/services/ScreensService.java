package com.learn.tixora.services;

import java.util.List;
import com.learn.tixora.dtos.ScreensDto;
import com.learn.tixora.entities.Theatres;

public interface ScreensService {

    ScreensDto addScreen(ScreensDto screensDto);

    ScreensDto updateScreen(ScreensDto screensDto, Integer id);

    ScreensDto getScreenById(Integer id);

    List<ScreensDto> getAllScreens();
    
    List<ScreensDto> getAllScreensByTheatre(Integer theatreId);

    void deleteScreen(Integer id);
}