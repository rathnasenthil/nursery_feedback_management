package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    ProductRepo productRepo;

    @Override
    public Product saveProduct(Product product) {
        return productRepo.save(product);
    }

    @Override
    public List<Product> getAll() {
        return productRepo.findAll();
    }

    @Override
    public Product updateProduct(long productId, Product product) {
        Optional<Product> existing = productRepo.findById(productId);
        if(existing.isPresent()){
            Product p = existing.get();
            p.setProductName(product.getProductName());
            p.setPrice(product.getPrice());
            //p.setCategoryId(product.getCategoryId());
            return productRepo.save(p);

        }
        return null;

    }

    @Override
    public Product getProductById(long productId) {
        return productRepo.findById(productId).orElse(null);
    }

    @Override
    public List<Product> getProductByName(String productName) {
        return productRepo.findByProductName(productName);
    }

    @Override
    public List<Product> getProductByCategoryName(String categoryName) {
        return productRepo.findProductByCategoryName(categoryName);
    }
}
