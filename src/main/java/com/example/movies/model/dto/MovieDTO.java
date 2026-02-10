package com.example.movies.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieDTO {
    private String title;
    private String genre;
    private Integer duration;
    private Double rating;
}