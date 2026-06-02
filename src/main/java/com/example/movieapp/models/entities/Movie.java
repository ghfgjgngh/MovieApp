package com.example.movieapp.models.entities;

import com.example.movieapp.models.dtos.MovieDto;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Movie {

    @Id
    @GeneratedValue
    private Integer id;
    private String title;
    private String director;
    private Integer releaseYear;
    private String genre;

    public Movie() {

    }

    public Movie(Integer id, String title, String director, Integer releaseYear, String genre) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseYear = releaseYear;
        this.genre = genre;
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public String getGenre() {
        return genre;
    }

    public static Movie fromDto(MovieDto movieDto) {
        return new Movie(
                movieDto.getId(),
                movieDto.getTitle(),
                movieDto.getDirector(),
                movieDto.getReleaseYear(),
                movieDto.getGenre()
        );
    }
}
