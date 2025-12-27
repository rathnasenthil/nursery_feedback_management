package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Rating;

public interface RatingService {
    Rating saveRating(Rating rating);
    List<Rating> getAll();
    Rating findByRatingId(long ratingId);
}
