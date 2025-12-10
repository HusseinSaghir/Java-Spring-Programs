package edu.wccnet.hsaghir.App.DAO;

import edu.wccnet.hsaghir.App.Entity.Movie;
import java.util.List;

public interface MovieDAO {
    List<Movie> getAllMovies();
    Movie getMovieById(int id);
    Movie getMovieByTitle(String title);
    List<Movie> searchMovies(String keyword);
    void saveMovie(Movie movie);
    void updateMovie(Movie movie);
}