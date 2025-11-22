package com.example.reddis1;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository repository;

    public DataInitializer(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() == 0) {
            for (int i = 1; i <= 30; i++) {
                Product product = new Product(
                        "Product " + i,
                        "Description for product " + i
                );
                repository.save(product);
            }
            System.out.println("Initialized 30 products");
        }
    }
}
