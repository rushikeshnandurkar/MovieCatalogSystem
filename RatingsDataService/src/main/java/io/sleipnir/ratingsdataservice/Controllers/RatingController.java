package io.sleipnir.ratingsdataservice.Controllers;


import io.sleipnir.ratingsdataservice.Models.Rating;
import io.sleipnir.ratingsdataservice.Models.UserRatings;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @GetMapping("/{movieId}")
    public Rating getRating(@PathVariable("movieId") String movieId) {
        return new Rating(movieId, 4);
    }

    @GetMapping("/user/{userId}")
    public UserRatings getUserRatings(@PathVariable("userId") String userId) {
        UserRatings userRating = new UserRatings();
        userRating.initData(userId);
        return userRating;

    }
}
