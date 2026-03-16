package com.learn.tixora.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.tixora.dtos.ShowsDto;
import com.learn.tixora.dtos.TheatresDto;
import com.learn.tixora.entities.Movies;
import com.learn.tixora.entities.Screens;
import com.learn.tixora.entities.Shows;
import com.learn.tixora.entities.Theatres;
import com.learn.tixora.repositories.MoviesRepository;
import com.learn.tixora.repositories.ScreensRepository;
import com.learn.tixora.repositories.ShowsRepository;
import com.learn.tixora.services.ShowsService;

@Service
public class ShowsServiceImpl implements ShowsService {

    @Autowired
    private ShowsRepository showsRepository;

    @Autowired
    private ModelMapper modelMapper;
    
    @Autowired
    private MoviesRepository moviesRepository;

    @Autowired
    private ScreensRepository screensRepository;
    @Override
    public ShowsDto addShow(ShowsDto showsDto) {

        Movies movie = moviesRepository.findById(showsDto.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        Screens screen = screensRepository.findById(showsDto.getScreenId())
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        Shows show = new Shows();
        show.setShowTime(showsDto.getShowTime());
        show.setBasePrice(showsDto.getBasePrice());
        show.setMovie(movie);
        show.setScreen(screen);

        Shows savedShow = showsRepository.save(show);

        ShowsDto dto = modelMapper.map(savedShow, ShowsDto.class);
        dto.setMovieId(movie.getId());
        dto.setScreenId(screen.getId());

        return dto;
    }

    @Override
    public ShowsDto updateShow(ShowsDto showsDto, Integer id) {

        Shows show = showsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        Movies movie = moviesRepository.findById(showsDto.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        Screens screen = screensRepository.findById(showsDto.getScreenId())
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        show.setShowTime(showsDto.getShowTime());
        show.setBasePrice(showsDto.getBasePrice());
        show.setMovie(movie);
        show.setScreen(screen);

        Shows updatedShow = showsRepository.save(show);

        ShowsDto dto = modelMapper.map(updatedShow, ShowsDto.class);
        dto.setMovieId(movie.getId());
        dto.setScreenId(screen.getId());

        return dto;
    }

    @Override
    public ShowsDto getShowById(Integer id) {

        Shows show = showsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        ShowsDto dto = modelMapper.map(show, ShowsDto.class);
        dto.setMovieId(show.getMovie().getId());
        dto.setScreenId(show.getScreen().getId());

        return dto;
    }

    @Override
    public List<ShowsDto> getAllShows() {

        List<Shows> shows = showsRepository.findAll();

        return shows.stream().map(show -> {
            ShowsDto dto = modelMapper.map(show, ShowsDto.class);
            dto.setMovieId(show.getMovie().getId());
            dto.setScreenId(show.getScreen().getId());
            return dto;
        }).toList();
    }

    @Override
    public void deleteShow(Integer id) {

        Shows show = showsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        showsRepository.delete(show);
    }

	@Override
	public List<ShowsDto> getShowsByMovieId(Integer movieId) {
		Movies movie = moviesRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
		List<Shows> shows = showsRepository.findByMovie(movie);
		return shows.stream().map(show -> {
            ShowsDto dto = modelMapper.map(show, ShowsDto.class);
            dto.setMovieId(show.getMovie().getId());
            dto.setScreenId(show.getScreen().getId());
            return dto;
        }).toList();
	}

	@Override
	public List<TheatresDto> getTheatresByMovieId(Integer movieId) {
		 List<Theatres> theatresByMovieId = showsRepository.findTheatresByMovieId(movieId);
		 return theatresByMovieId.stream().map(t->modelMapper.map(t, TheatresDto.class)).toList();
	}
}