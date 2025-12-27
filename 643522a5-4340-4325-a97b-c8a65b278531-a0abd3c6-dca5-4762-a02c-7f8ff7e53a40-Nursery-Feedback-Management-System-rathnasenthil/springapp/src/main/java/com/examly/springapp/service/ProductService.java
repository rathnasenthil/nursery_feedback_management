package com.examly.springapp.service;



import java.util.List;

import com.examly.springapp.model.Product;



public interface ProductService {
    Product saveProduct(Product product);
    List<Product> getAll();
    Product updateProduct(long productId, Product product);
    Product getProductById(long productId);
    List<Product> getProductByName(String productName);
    List<Product> getProductByCategoryName(String categoryName);

    
    
}
