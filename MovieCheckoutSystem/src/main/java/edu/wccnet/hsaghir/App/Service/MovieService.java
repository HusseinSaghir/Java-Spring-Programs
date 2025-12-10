package edu.wccnet.hsaghir.App.Service;

import edu.wccnet.hsaghir.App.Entity.Movie;
import java.util.List;

public interface MovieService {
    List<Movie> getAllMovies();
    Movie getMovieById(int id);
    Movie getMovieByTitle(String title);
    List<Movie> searchMovies(String keyword);
    void saveMovie(Movie movie);
}