package edu.wccnet.hsaghir.springMVC.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {
	
	// Add a root mapping to avoid 404 on application startup
	@RequestMapping("/")
	public String home() {
		return "redirect:/showForm";
	}
	
	@RequestMapping("/showForm")
	public String showForm() {
		// Fixed: changed "info form" to "info-form" to match JSP filename
		return "info-form";
	}
	
	@RequestMapping("/processForm") 
	public String processForm(HttpServletRequest request, Model model) {
		String newPetName = request.getParameter("petName");
		newPetName = new StringBuilder(newPetName).reverse().toString();
		model.addAttribute("newPetName", newPetName);
		return "confirmation";
	}
	
	@RequestMapping("/processFormV2")
	public String processFormV2(
			@RequestParam("petName") String allCapPetName, 
			Model model) {
		
		allCapPetName = allCapPetName.toUpperCase();
		// Fixed: was adding 'model' instead of 'allCapPetName'
		model.addAttribute("allCapPetName", allCapPetName);
		return "confirmation";
	}
}