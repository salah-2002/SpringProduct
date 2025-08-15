package com.example.productapp;

import com.example.productapp.entities.Product;
import com.example.productapp.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.stream.IntStream;

@Component
class DataInit {
  @Bean CommandLineRunner seed(ProductRepository repo){
    return args -> {
      if (repo.count() == 0) {
        IntStream.rangeClosed(1, 20).forEach(i -> {
          Product p = new Product();
          p.setName("Produit " + i);
          p.setPrice(BigDecimal.valueOf(10 + i * 2.5));
          p.setQuantity(5 + i);
          repo.save(p);
        });
      }
    };
  }
}
