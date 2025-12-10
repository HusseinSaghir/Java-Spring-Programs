package edu.wccnet.hsaghir.App.Controller;

import edu.wccnet.hsaghir.App.Entity.Checkout;
import edu.wccnet.hsaghir.App.Entity.Customer;
import edu.wccnet.hsaghir.App.Entity.Movie;
import edu.wccnet.hsaghir.App.Service.CheckoutService;
import edu.wccnet.hsaghir.App.Service.CustomerService;
import edu.wccnet.hsaghir.App.Service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/movie")
public class MovieController {
    
    @Autowired
    private MovieService movieService;
    
    @Autowired
    private CustomerService customerService;
    
    @Autowired
    private CheckoutService checkoutService;
    
    private int currentCustomerId = 1; // Default customer
    
    @GetMapping("/")
    public String redirectToHome() {
        return "redirect:/movie/home";
    }
    
    @GetMapping("/home")
    public String showHome(Model model) {
        List<Customer> customers = customerService.getAllCustomers();
        List<Movie> movies = movieService.getAllMovies();
        Customer currentCustomer = customerService.getCustomerById(currentCustomerId);
        
        model.addAttribute("customers", customers);
        model.addAttribute("movies", movies);
        model.addAttribute("currentCustomer", currentCustomer);
        model.addAttribute("newMovie", new Movie());
        
        return "home";
    }
    
    @PostMapping("/switchCustomer")
    public String switchCustomer(@RequestParam("customerId") int customerId) {
        this.currentCustomerId = customerId;
        return "redirect:/movie/home";
    }
    
    @PostMapping("/addMovie")
    public String addMovie(@ModelAttribute("newMovie") Movie movie) {
        movie.setAvailableCopies(movie.getTotalCopies());
        movieService.saveMovie(movie);
        return "redirect:/movie/home";
    }
    
    @GetMapping("/search")
    public String searchMovies(@RequestParam("keyword") String keyword, Model model) {
        List<Movie> movies = movieService.searchMovies(keyword);
        List<Customer> customers = customerService.getAllCustomers();
        Customer currentCustomer = customerService.getCustomerById(currentCustomerId);
        
        model.addAttribute("customers", customers);
        model.addAttribute("movies", movies);
        model.addAttribute("currentCustomer", currentCustomer);
        model.addAttribute("searchKeyword", keyword);
        model.addAttribute("newMovie", new Movie());
        
        return "home";
    }
    
    @PostMapping("/checkout")
    public String checkoutMovie(@RequestParam("movieId") int movieId, Model model) {
        boolean success = checkoutService.checkoutMovie(currentCustomerId, movieId);
        
        if (!success) {
            model.addAttribute("error", "Unable to checkout movie. Check availability.");
        }
        
        return "redirect:/movie/home";
    }
    
    @PostMapping("/return")
    public String returnMovie(@RequestParam("movieId") int movieId, Model model) {
        boolean success = checkoutService.returnMovie(currentCustomerId, movieId);
        
        if (!success) {
            model.addAttribute("error", "Unable to return movie.");
        }
        
        return "redirect:/movie/home";
    }
    
    @GetMapping("/history")
    public String showCheckoutHistory(Model model) {
        List<Checkout> checkouts = checkoutService.getCheckoutHistory(currentCustomerId);
        Customer currentCustomer = customerService.getCustomerById(currentCustomerId);
        List<Customer> customers = customerService.getAllCustomers();
        
        model.addAttribute("checkouts", checkouts);
        model.addAttribute("currentCustomer", currentCustomer);
        model.addAttribute("customers", customers);
        
        return "history";
    }
}