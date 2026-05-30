package com.erp.erpdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {

    @Autowired
    ProductRepository repo;

    //@GetMapping("/")
    //public String home() {
      //  return "Backend Working 🚀";
    // }

    @GetMapping("/add")
    public String addProduct(@RequestParam String name) {

        Product p = new Product();

        p.setName(name);

        repo.save(p);

        return "Product Saved Successfully 🚀";
    }
}