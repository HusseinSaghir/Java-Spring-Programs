package edu.wccnet.hsaghir.App.Service;

import edu.wccnet.hsaghir.App.DAO.CheckoutDAO;
import edu.wccnet.hsaghir.App.DAO.CustomerDAO;
import edu.wccnet.hsaghir.App.DAO.MovieDAO;
import edu.wccnet.hsaghir.App.Entity.Checkout;
import edu.wccnet.hsaghir.App.Entity.Customer;
import edu.wccnet.hsaghir.App.Entity.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.List;

@Service
public class CheckoutServiceImpl implements CheckoutService {
    
    @Autowired
    private CheckoutDAO checkoutDAO;
    
    @Autowired
    private CustomerDAO customerDAO;
    
    @Autowired
    private MovieDAO movieDAO;
    
    @Override
    @Transactional
    public boolean checkoutMovie(int customerId, int movieId) {
        Customer customer = customerDAO.getCustomerById(customerId);
        Movie movie = movieDAO.getMovieById(movieId);
        
        if (customer == null || movie == null) {
            return false;
        }
        
        // Check if copies are available
        if (movie.getAvailableCopies() <= 0) {
            return false;
        }
        
        // Check if customer already has this movie checked out
        Checkout existingCheckout = checkoutDAO.getActiveCheckout(customerId, movieId);
        if (existingCheckout != null) {
            return false;
        }
        
        // Create checkout record
        Checkout checkout = new Checkout(customer, movie);
        checkoutDAO.saveCheckout(checkout);
        
        // Decrease available copies
        movie.setAvailableCopies(movie.getAvailableCopies() - 1);
        movieDAO.updateMovie(movie);
        
        return true;
    }
    
    @Override
    @Transactional
    public boolean returnMovie(int customerId, int movieId) {
        Checkout checkout = checkoutDAO.getActiveCheckout(customerId, movieId);
        
        if (checkout == null) {
            return false;
        }
        
        // Mark as returned
        checkout.setReturned(true);
        checkout.setReturnDate(new Date());
        checkoutDAO.updateCheckout(checkout);
        
      
        Movie movie = checkout.getMovie();
        movie.setAvailableCopies(movie.getAvailableCopies() + 1);
        movieDAO.updateMovie(movie);
        
        return true;
    }
    
    @Override
    @Transactional
    public List<Checkout> getCheckoutHistory(int customerId) {
        return checkoutDAO.getCheckoutHistoryByCustomerId(customerId);
    }
}