package com.example.cartapp.console;

import com.example.cartapp.model.Product;
import com.example.cartapp.repo.ProductRepository;
import com.example.cartapp.service.Cart;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.context.ApplicationContext;

import java.util.Scanner;

@Component
public class CartConsoleRunner implements CommandLineRunner {

    private final ProductRepository repo;
    private final ApplicationContext context;

    public CartConsoleRunner(ProductRepository repo, ApplicationContext context) {
        this.repo = repo;
        this.context = context;
    }

    @Override
    public void run(String... args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Cart cart = context.getBean(Cart.class); // ← prototype bean

        while (true) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Показати товари");
            System.out.println("2. Додати товар у кошик");
            System.out.println("3. Видалити товар");
            System.out.println("4. Показати кошик");
            System.out.println("5. Новий кошик");
            System.out.println("6. Вийти");
            System.out.print("> ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    repo.getAll().forEach(System.out::println);
                    break;

                case 2:
                    System.out.print("ID для додавання: ");
                    int addId = sc.nextInt();
                    Product p = repo.findById(addId);
                    if (p != null) cart.add(p);
                    else System.out.println("Не знайдено.");
                    break;

                case 3:
                    System.out.print("ID для видалення: ");
                    cart.remove(sc.nextInt());
                    break;

                case 4:
                    cart.show();
                    break;

                case 5:
                    cart = context.getBean(Cart.class); // ← новий кошик
                    System.out.println("Створено новий кошик!");
                    break;

                case 6:
                    System.out.println("До зустрічі!");
                    System.exit(0);
            }
        }
    }
}
