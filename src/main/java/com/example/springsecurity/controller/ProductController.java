package com.example.springsecurity.controller;

import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/product")
public class ProductController {

    List<  Product> products = new ArrayList<>(
            List.of (
                    new Product(1l,"laptop", 999.99),
                    new Product(2l,"smartphone", 500.99),
                    new Product(3l,"tablet", 600.99)
            )

    );
    public record Product(Long id, String name, double price ){}
    @GetMapping("/all")
    public List<Product> getAllProducts(){
        return products;


    }
    @PostMapping("/Add")
    public Product addProduct(@RequestBody Product product){
        products.add(product);
        return product;
    }

}
