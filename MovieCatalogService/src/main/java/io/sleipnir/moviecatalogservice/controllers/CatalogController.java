package io.sleipnir.moviecatalogservice.controllers;

import io.sleipnir.moviecatalogservice.models.CatalogItem;
import io.sleipnir.moviecatalogservice.models.CatalogItems;
import io.sleipnir.moviecatalogservice.models.MovieInfo;
import io.sleipnir.moviecatalogservice.models.UserRatings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/catalog")
public class CatalogController {

    @Autowired
    RestTemplate restTemplate;

    @GetMapping("/{userId}")
    public CatalogItems getCatalog(@PathVariable("userId") String userId) {

        UserRatings userRatings = restTemplate.getForObject("http://ratingsdataservice/ratings/user/"+userId, UserRatings.class);
        List<CatalogItem> catalogItems = userRatings.getRatings().stream().map(rating -> {
            MovieInfo movieInfo = restTemplate.getForObject("http://movieinfoservice/movies/"+rating.getMovieId(), MovieInfo.class);
            return new CatalogItem(movieInfo.getName(), movieInfo.getDescription(), rating.getRating());
        }).toList();

        return new CatalogItems(catalogItems);
    }
}
