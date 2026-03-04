package io.sleipnir.movieinfoservice.controllers;

import io.sleipnir.movieinfoservice.models.MovieInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/movies")
public class MovieInfoController {

    @GetMapping("/{movieId}")
    public MovieInfo getMovieInfo(@PathVariable("movieId")  String movieId) {
        log.debug(movieId);
        MovieInfo movie = new MovieInfo(movieId, "The Matrix", "A computer hacker learns about the true nature of his reality and his role in the war against its controllers.");
        return movie;
    }
}
