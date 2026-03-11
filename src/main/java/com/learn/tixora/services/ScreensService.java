package com.learn.tixora.services;

import java.util.List;
import com.learn.tixora.dtos.ScreensDto;

public interface ScreensService {

    ScreensDto addScreen(ScreensDto screensDto);

    ScreensDto updateScreen(ScreensDto screensDto, Integer id);

    ScreensDto getScreenById(Integer id);

    List<ScreensDto> getAllScreens();

    void deleteScreen(Integer id);
}