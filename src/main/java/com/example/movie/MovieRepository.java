// Write your code here
package com.example.movie;

import java.util.*;

public interface MovieRepository {

    List<Movie> MovieList();

    Movie addMovie(Movie movie);

    Movie getMovieById(int movieId);

    Movie updateMovie(int movieId, Movie movie);

    void deleteMovie(int movieId);
}
