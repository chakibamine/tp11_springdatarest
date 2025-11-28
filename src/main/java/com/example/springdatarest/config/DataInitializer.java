package com.example.springdatarest.config;

import com.example.springdatarest.entity.Category;
import com.example.springdatarest.entity.Product;
import com.example.springdatarest.repository.CategoryRepository;
import com.example.springdatarest.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(CategoryRepository categoryRepository, ProductRepository productRepository) {
        return args -> {
            // Create categories
            Category electronics = new Category(null, "Electronics", "Electronic devices and accessories", null);
            Category books = new Category(null, "Books", "Books and publications", null);
            Category clothing = new Category(null, "Clothing", "Apparel and fashion", null);

            categoryRepository.save(electronics);
            categoryRepository.save(books);
            categoryRepository.save(clothing);

            // Create products
            productRepository.save(new Product(null, "Laptop", "High-performance laptop", 999.99, 10, electronics));
            productRepository.save(new Product(null, "Smartphone", "Latest smartphone model", 699.99, 25, electronics));
            productRepository.save(new Product(null, "Headphones", "Wireless headphones", 149.99, 50, electronics));

            productRepository.save(new Product(null, "Java Programming", "Learn Java from scratch", 39.99, 100, books));
            productRepository.save(new Product(null, "Spring Boot Guide", "Master Spring Boot", 49.99, 75, books));

            productRepository.save(new Product(null, "T-Shirt", "Cotton t-shirt", 19.99, 200, clothing));
            productRepository.save(new Product(null, "Jeans", "Classic blue jeans", 59.99, 80, clothing));

            System.out.println("Database initialized with sample data!");
        };
    }
}
