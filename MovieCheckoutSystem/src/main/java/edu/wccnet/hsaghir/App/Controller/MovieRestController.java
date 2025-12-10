package edu.wccnet.hsaghir.App.Controller;

import edu.wccnet.hsaghir.App.Entity.Checkout;
import edu.wccnet.hsaghir.App.Entity.Movie;
import edu.wccnet.hsaghir.App.Service.CheckoutService;
import edu.wccnet.hsaghir.App.Service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MovieRestController {
    
    @Autowired
    private MovieService movieService;
    
    @Autowired
    private CheckoutService checkoutService;
    
    @GetMapping("/movies")
    public ResponseEntity<List<Movie>> getAllMovies() {
        List<Movie> movies = movieService.getAllMovies();
        return new ResponseEntity<>(movies, HttpStatus.OK);
    }
    
    @GetMapping("/movies/title/{title}")
    public ResponseEntity<?> getMovieByTitle(@PathVariable String title) {
        Movie movie = movieService.getMovieByTitle(title);
        
        if (movie == null) {
            return new ResponseEntity<>("Movie not found with title: " + title, HttpStatus.NOT_FOUND);
        }
        
        return new ResponseEntity<>(movie, HttpStatus.OK);
    }
    
    @GetMapping("/movies/search")
    public ResponseEntity<List<Movie>> searchMovies(@RequestParam String keyword) {
        List<Movie> movies = movieService.searchMovies(keyword);
        return new ResponseEntity<>(movies, HttpStatus.OK);
    }
    
    @GetMapping("/checkout/history/{customerId}")
    public ResponseEntity<?> getCheckoutHistory(@PathVariable int customerId) {
        List<Checkout> checkouts = checkoutService.getCheckoutHistory(customerId);
        
        if (checkouts.isEmpty()) {
            return new ResponseEntity<>("No checkout history found for customer ID: " + customerId, 
                                      HttpStatus.NOT_FOUND);
        }
        
        return new ResponseEntity<>(checkouts, HttpStatus.OK);
    }
    
    @PostMapping("/movies")
    public ResponseEntity<String> addMovie(@RequestBody Movie movie) {
        try {
            movieService.saveMovie(movie);
            return new ResponseEntity<>("Movie added successfully", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error adding movie: " + e.getMessage(), 
                                      HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}