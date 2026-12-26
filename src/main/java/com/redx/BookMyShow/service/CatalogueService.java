package com.redx.BookMyShow.service;


import com.redx.BookMyShow.dto.MovieResponse;
import com.redx.BookMyShow.dto.ShowResponse;
import com.redx.BookMyShow.dto.TheatreResponse;
import com.redx.BookMyShow.repository.MovieRepository;
import com.redx.BookMyShow.repository.ShowRepository;
import com.redx.BookMyShow.repository.ShowSeatRepository;
import com.redx.BookMyShow.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CatalogueService {

    private final MovieRepository movieRepository;

    private final TheatreRepository theatreRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;

    public CatalogueService(MovieRepository movieRepository, TheatreRepository theatreRepository, ShowRepository showRepository, ShowSeatRepository showSeatRepository) {
        this.movieRepository = movieRepository;
        this.theatreRepository = theatreRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
    }

    public List<MovieResponse> movies(){
        return movieRepository.findByActiveTrueOrderByTitle().stream.map(MovieResponse::from).toList();
    }

    public List<TheatreResponse> theatres(String city){
        return theatreRepository.findByCityIgnoreCaseOrderByName(city).stream().map(TheatreRepository::from).toList();
    }

    public List<ShowResponse> shows(String city, LocalDateTime date){
        LocalDateTime from = date.atStartOfDay();
        return showRepository.findActiveShows(city,from,from.plusDays(1)).stream().map(show -> ShowResponse.from(show,showSeatRepository.findAvailableLabels(show.getId()))).toList();
    }
}
