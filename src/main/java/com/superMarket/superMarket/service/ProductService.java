package com.superMarket.superMarket.service;

import com.superMarket.superMarket.model.Product;
import com.superMarket.superMarket.repo.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    ProductRepository productRepository;

    ProductService(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    public List<Product> browse()
    {
        return productRepository.findAll();
    }

    public List<Product> browseProductBycatergory(String category)
    {
        return  productRepository.findAll().stream().filter(product -> product.getProductCategory().getName().equals(category)).toList();
    }

    public List<Product> browseProductById(List<Long> id)
    {
        return productRepository.findAllById(id).stream().filter(p -> p.getProductId().equals(id)).toList();
    }

    public Product createProduct(Product product) {
         return productRepository.save(product);
    }
}
