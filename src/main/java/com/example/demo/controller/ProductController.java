package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @GetMapping("/{id}")
    public String getProduct(@PathVariable int id) {
        if(id == 0){
            throw new RuntimeException("Product not found!");
        }
        return "Product ID: " + id;
    }
}