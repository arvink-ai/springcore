package io.github.arvin.skeleton.service;

import io.github.arvin.skeleton.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>();
    public void addProduct(Product p) {
        products.add(p);
    }
    public List<Product> findAll() {
        if(products.isEmpty()) {
            products.add(new Product("Sample Product 1", 10.0));
            products.add(new Product("Sample Product 2", 20.0));
        }
        return products;
    }
}
