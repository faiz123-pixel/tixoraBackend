package com.learn.tixora.services;

import java.util.List;
import com.learn.tixora.dtos.ShowsDto;
import com.learn.tixora.dtos.TheatresDto;

public interface ShowsService {

    ShowsDto addShow(ShowsDto showsDto);

    ShowsDto updateShow(ShowsDto showsDto, Integer id);

    ShowsDto getShowById(Integer id);

    List<ShowsDto> getAllShows();

    List<ShowsDto> getShowsByMovieId(Integer movieId);
    
    List<TheatresDto> getTheatresByMovieId(Integer movieId);
    
    void deleteShow(Integer id);
}