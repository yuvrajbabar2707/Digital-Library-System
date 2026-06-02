package com.adhiandjava.controller;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.adhiandjava.entity.Product;
import com.adhiandjava.repo.Peoductrepo;

@Controller
public class ProductController {
	
	
	@Autowired
	Peoductrepo pcs;
	
	@GetMapping("/abcd")
	public String sda( Model model  )
	{
		
		
		return "abc";
	}
	
	@GetMapping("/save")
	public String yuvi(@RequestParam int id , Model model)
	{
		
	  Optional<Product> byId = pcs.findById(id);
		
	  if(byId.isPresent())
	  {
		  Product product = byId.get();
		  
		  model.addAttribute("Product", product);
		  
	  }
	  else
	  {
		  model.addAttribute("mgs", "Product not present by Id :"+id);
	  }
	  
	  
		return "abc";
	}

	
	

}
