package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Product;

public interface ProductService {

    public Product createProduct(Product prod);

    public List<Product> getAllProducts();

    public Product getProductById(Long id);

    public Product updateProduct(Long id,Product updateProduct);

    public void deleteProduct(Long id);
        
}
