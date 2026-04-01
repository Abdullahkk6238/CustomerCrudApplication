package com.abdullah.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.abdullah.entities.Customer;
import com.abdullah.service.CustomerService;

import jakarta.validation.Valid;

@Controller
public class HomeController {
	
	private final CustomerService customerService;
	
	
	
	public HomeController(CustomerService customerService) {
		this.customerService = customerService;
	}


	@GetMapping("/")
	public String home( Model model) {
		
		List<Customer> customerList =  customerService.getAllCustomer();
		model.addAttribute("customerList", customerList);
		return "home";
	}
	
	@GetMapping("/create")
	public String create(Model model) {
		Customer customer = new Customer();
		model.addAttribute(customer);
		return "create";
	}
	
	@PostMapping("/save")
	public String save(@Valid @ModelAttribute("customer") Customer customer,
													BindingResult bindingResult,
													RedirectAttributes redirectAttributes,
													Model model) {
		if(bindingResult.hasErrors()) {
			return "/create";
		}
		
		customerService.save(customer);
		
		redirectAttributes.addFlashAttribute("message", "customer created successfully");
		
		return "redirect:/";
	}
	
	@GetMapping("/customer/{id}")
	public String show(@PathVariable long id, Model model) {
		customerService.getCustomerById(id).ifPresent(customer -> model.addAttribute("customer", customer));
		return "show";
	}
	
	@GetMapping("/customer/{id}/edit")
	public String edit(@PathVariable long id, Model model) {
		Optional<Customer> customer = Optional.ofNullable(customerService.getCustomerById(id).orElse(null));
		model.addAttribute("customer", customer.get());
		return "create";
	}
	
	@GetMapping("/customer/{id}/delete")
	public String delete(@PathVariable long id, RedirectAttributes redirectAttributes) {
		customerService.deleteById(id);
		redirectAttributes.addFlashAttribute("message", "customer deleted successfully");
		return "redirect:/";
	}
	
	
}
