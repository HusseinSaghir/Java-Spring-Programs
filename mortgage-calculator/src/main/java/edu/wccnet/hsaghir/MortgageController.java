package edu.wccnet.hsaghir;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

//Below our controller will mark this class as a MVC Spring controller
//This will also be our projects entry point alongside the dispatcher-servlet and web.xml
@Controller
public class MortgageController {

	//Will automatically get our dependencies
    @Autowired
    private MortgageService mortgageService;

    //URL root
    @GetMapping("/")
    public String index() {
        return "redirect:/calculator";
    }

    // The mapping displays the calculator form page
    @GetMapping("/calculator")
    public String calculator() {
        return "calculator";
    }

    
    //Calculates information passed through
    @PostMapping("/calculate")
    public String calculate(
            @RequestParam(name = "principal", defaultValue = "0") double principal,
            @RequestParam(name = "downPayment", defaultValue = "0") double downPayment,
            @RequestParam(name = "interestRate", defaultValue = "0") double interestRate,
            @RequestParam(name = "loanTerm", defaultValue = "0") int loanTerm,
            Model model) {

    	//This will catch any errors that occur and just return us to the calculator
        try {
            double monthlyPayment = mortgageService.calculateMonthlyPayment(principal, 
                                                                           downPayment, 
                                                                           interestRate, 
                                                                           loanTerm);

            List<MortgagePayment> schedule = mortgageService.generateAmortizationSchedule(principal, 
                                                                                          downPayment, 
                                                                                          interestRate, 
                                                                                          loanTerm);

            model.addAttribute("principal", principal);
            model.addAttribute("downPayment", downPayment);
            model.addAttribute("interestRate", interestRate);
            model.addAttribute("loanTerm", loanTerm);
            model.addAttribute("loanAmount", principal - downPayment);
            model.addAttribute("monthlyPayment", CalculatorUtil.round(monthlyPayment, 2));
            model.addAttribute("schedule", schedule);

        } catch (Exception e) {
            return "calculator";
        }

        return "results";
    }
}