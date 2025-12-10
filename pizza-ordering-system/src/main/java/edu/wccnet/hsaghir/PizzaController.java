package edu.wccnet.hsaghir;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;

@Controller
@RequestMapping("/")
public class PizzaController {

    @Autowired
    private PizzaService pizzaService;

    @GetMapping
    public String showOrderForm(Model model) {
        model.addAttribute("pizza", new Pizza());
        model.addAttribute("states", pizzaService.getStateList());
        model.addAttribute("sizes", pizzaService.getSizeList());
        model.addAttribute("toppings", pizzaService.getToppingList());
        return "orderForm";
    }

    @PostMapping("/order")
    public String submitOrder(@Valid Pizza pizza, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("states", pizzaService.getStateList());
            model.addAttribute("sizes", pizzaService.getSizeList());
            model.addAttribute("toppings", pizzaService.getToppingList());
            return "orderForm";
        }

        model.addAttribute("pizza", pizza);
        return "confirmation";
    }

}