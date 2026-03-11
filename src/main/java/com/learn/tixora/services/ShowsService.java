package com.learn.tixora.services;

import java.util.List;
import com.learn.tixora.dtos.ShowsDto;

public interface ShowsService {

    ShowsDto addShow(ShowsDto showsDto);

    ShowsDto updateShow(ShowsDto showsDto, Integer id);

    ShowsDto getShowById(Integer id);

    List<ShowsDto> getAllShows();

    void deleteShow(Integer id);
}