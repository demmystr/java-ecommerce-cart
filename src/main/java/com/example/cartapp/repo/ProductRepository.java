package com.example.cartapp.repo;

import com.example.cartapp.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {

    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        products.add(new Product(1, "Apple", 25));
        products.add(new Product(2, "Milk", 32.5));
        products.add(new Product(3, "Bread", 18));
        products.add(new Product(4, "Coffee", 120));
    }

    public List<Product> getAll() {
        return products;
    }

    public Product findById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
