package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {
    
    private final ProductRepo repo;

    public ProductServiceImpl(ProductRepo repo) {
        this.repo = repo;
    }

    public Product createProduct(Product prod){
        return repo.save(prod);
    }

    public List<Product> getAllProducts(){
        List<Product> products=repo.findAll();
        if(products.isEmpty()){
            throw new RuntimeException("No Product found");
        }
        else{
            return products;
        }
    }

    public Product getProductById(Long id){
        Optional<Product> product=repo.findById(id);
        if(product.isPresent()){
            return product.get();
        }
        else{
            throw new RuntimeException("No product found");
        }
    }

    public Product updateProduct(Long id,Product updateProduct){
        Product existingProduct=repo.findById(id).orElseThrow(()->new RuntimeException("No file found"));

        existingProduct.setProductName(updateProduct.getProductName());
        existingProduct.setPrice(updateProduct.getPrice());
        existingProduct.setDescription(updateProduct.getDescription());
        existingProduct.setStockQuantity(updateProduct.getStockQuantity());

        return repo.save(existingProduct);
    }
    
    public void deleteProduct(Long id){
        if(repo.existsById(id)){
            repo.deleteById(id);
        }
        else{
            throw new RuntimeException("No product found");
        }
    }
}
