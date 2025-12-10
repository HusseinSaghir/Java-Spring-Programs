package edu.wccnet.hsaghir.App.Service;

import edu.wccnet.hsaghir.App.DAO.MovieDAO;
import edu.wccnet.hsaghir.App.Entity.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {
    
    @Autowired
    private MovieDAO movieDAO;
    
    @Override
    @Transactional
    public List<Movie> getAllMovies() {
        return movieDAO.getAllMovies();
    }
    
    @Override
    @Transactional
    public Movie getMovieById(int id) {
        return movieDAO.getMovieById(id);
    }
    
    @Override
    @Transactional
    public Movie getMovieByTitle(String title) {
        return movieDAO.getMovieByTitle(title);
    }
    
    @Override
    @Transactional
    public List<Movie> searchMovies(String keyword) {
        return movieDAO.searchMovies(keyword);
    }
    
    @Override
    @Transactional
    public void saveMovie(Movie movie) {
        movieDAO.saveMovie(movie);
    }
}