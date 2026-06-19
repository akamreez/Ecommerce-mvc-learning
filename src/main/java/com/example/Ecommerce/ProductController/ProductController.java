package com.example.Ecommerce.ProductController;

import java.util.List;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.ui.Model; // this is correct model import
import org.springframework.web.bind.annotation.*;

import com.example.Ecommerce.service.ProductService;

//import ch.qos.logback.core.model.Model; // this is wrong Model import

import com.example.Ecommerce.entity.*;

@Controller
public class ProductController {

	
	@Autowired
	private ProductService ps;
	
	@GetMapping("/")
	public String home(Model model) { // home means getallproducts to see all products
		
		List<Product> products = ps.getAllProducts();
		model.addAttribute("products",products);
		return "home";
		
		
		
	}
	
	@GetMapping("/create")
	public String showCreateForm()
	{
		//This function is to open the form and not submit the form , opening the form need getmapping and submitting
		// needs postmapping
	    return "create-product";
	}
	
	@PostMapping("/create") // notice the same link as getmapping
	public String submitCreateForm(Product product) {
		
		ps.CreateProduct(product);
		return "redirect:/";
	}
	
	
	@GetMapping("/delete/{id}")
	public String deleteProduct(@PathVariable int id)
	{
	    ps.deleteProductbyId(id);

	    return "redirect:/";
	}
	
	@GetMapping("/update/{id}")
	public String showUpdateForm(
	        @PathVariable int id,
	        Model model)
	{
	    Product product = ps.getProductbyId(id);

	    model.addAttribute("product", product);

	    return "update-product"; //shows use the editable form filled with data , here u can change the values and click submit
	}
	
	@GetMapping("/product/{id}")
	public String getProductById(
	        @PathVariable int id,
	        Model model)
	{
	    Product product = ps.getProductbyId(id);

	    model.addAttribute("product", product);

	    return "view-product";
	}
	
	
}
