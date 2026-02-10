package com.example.movies.service;

import com.example.movies.model.dto.MovieDTO;
import com.example.movies.model.entity.Movie;
import java.util.List;

public interface MovieService {
    Movie create(MovieDTO dto);
    Movie getById(Long id);
    List<Movie> getAll();
    Movie update(Long id, MovieDTO dto);
    void delete(Long id);
}