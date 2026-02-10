package com.example.movies.service.impl;

import com.example.movies.model.dto.MovieDTO;
import com.example.movies.model.entity.Movie;
import com.example.movies.repository.MovieRepository;
import com.example.movies.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceimpl implements MovieService {
    private final MovieRepository movieRepository;

    @Override
    public Movie create(MovieDTO dto) {
        Movie movie = Movie.builder()
                .title(dto.getTitle())
                .genre(dto.getGenre())
                .duration(dto.getDuration())
                .rating(dto.getRating())
                .build();
        return movieRepository.save(movie);
    }

    @Override
    public List<Movie> getAll() { return movieRepository.findAll(); }

    @Override
    public Movie getById(Long id) {
        return movieRepository.findById(id).orElseThrow(() -> new RuntimeException("Movie is not found with an id: " + id));
    }

    @Override
    public Movie update(Long id, MovieDTO dto) {
        Movie movie = getById(id);
        movie.setTitle(dto.getTitle());
        movie.setGenre(dto.getGenre());
        movie.setDuration(dto.getDuration());
        movie.setRating(dto.getRating());
        return movieRepository.save(movie);
    }

    @Override
    public void delete(Long id) {
        if (!movieRepository.existsById(id)) {
            throw new RuntimeException("Movie is not found with an id: " + id);
        }
        movieRepository.deleteById(id);
    }
}