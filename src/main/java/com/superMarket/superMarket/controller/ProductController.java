package com.superMarket.superMarket.controller;

import com.superMarket.superMarket.model.Product;
import com.superMarket.superMarket.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductService productService;

    ProductController(ProductService productService)
    {
        this.productService=productService;
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllOrders() {
        List<Product> products = productService.browse();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<List<Product>> getProductByCategory(@PathVariable String categoryId)
    {
        List<Product> products = productService.browseProductBycatergory(categoryId);
        return ResponseEntity.ok(products);
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product)
    {
        return ResponseEntity.ok(productService.createProduct(product));
    }

}
