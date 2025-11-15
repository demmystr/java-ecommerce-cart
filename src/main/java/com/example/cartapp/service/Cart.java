package com.example.cartapp.service;

import com.example.cartapp.model.Product;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private final List<Product> items = new ArrayList<>();

    public void add(Product p) {
        items.add(p);
        System.out.println("Додано: " + p.getName());
    }

    public void remove(int id) {
        boolean removed = items.removeIf(p -> p.getId() == id);
        System.out.println(removed ? "Видалено." : "Товар не знайдено у кошику.");
    }

    public void show() {
        if (items.isEmpty()) {
            System.out.println("Кошик порожній.");
            return;
        }
        System.out.println("=== Кошик ===");
        items.forEach(System.out::println);
    }
}
