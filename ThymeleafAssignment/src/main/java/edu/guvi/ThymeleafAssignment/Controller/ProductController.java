package edu.guvi.ThymeleafAssignment.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


import edu.guvi.ThymeleafAssignment.Service.ProductService;
import edu.guvi.ThymeleafAssignment.model.Product;


@Controller
public class ProductController {

    @Autowired
    ProductService productService;
    

    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Show form to add product
    @GetMapping("/addProduct")
    public String showAddProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "addProduct";
    }

    // Handle form submission
    @PostMapping("/addProduct")
    public String addProduct(@ModelAttribute Product product) {
        productService.saveProduct(product);
        return "redirect:/displayProducts";
    }

    // Display all products
    @GetMapping("/displayProducts")
    public String displayProducts(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "displayProducts";
    }

    // Display products by category
    @GetMapping("/displayProducts/{category}")
    public String displayProductsByCategory(@PathVariable String category, Model model) {
        List<Product> products = productService.getProductsByCategory(category);
        model.addAttribute("products", products);
        return "displayProducts";
    }
}
