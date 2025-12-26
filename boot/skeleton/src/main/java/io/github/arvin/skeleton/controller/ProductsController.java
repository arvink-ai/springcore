package io.github.arvin.skeleton.controller;

import io.github.arvin.skeleton.model.Product;
import io.github.arvin.skeleton.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class ProductsController {
    private final ProductService productService;
    public ProductsController(
            ProductService productService) {
        this.productService = productService;
    }
    @RequestMapping("/products")
    public String viewProducts(Model model) {
        var products = productService.findAll();
        model.addAttribute("products", products);
        return "products";
    }

    @RequestMapping(path="/products", method = RequestMethod.POST)
    public String addProduct(@ModelAttribute Product p, Model model) {
        productService.addProduct(p);
        var products = productService.findAll();
        model.addAttribute("products", products);
        return "products";
    }
}
