package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    ProductService productService;
    @PostMapping
    public ResponseEntity<Product> saveProduct(@RequestBody Product product){
        Product p = productService.saveProduct(product);
        if(p!=null){
            return new ResponseEntity<>(p,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @GetMapping
    public ResponseEntity<List<Product>> getAll(){
        List<Product> products = productService.getAll();
        if(!products.isEmpty()){
            return new ResponseEntity<>(products, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable long id){
        Product p = productService.getProductById(id);
        if(p!=null){
            return new ResponseEntity<>(p,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable long id, @RequestBody Product product){
        Product updated = productService.updateProduct(id,product);
        if(updated!=null){
            return new ResponseEntity<>(updated,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/name/{productName}")
    public ResponseEntity<?> getProductByName(@PathVariable String productName){
        List<Product> p = productService.getProductByName(productName);
        if(!p.isEmpty()){
            return new ResponseEntity<>(p, HttpStatus.OK);
        }
        return new ResponseEntity<>("No products found with name: " + productName,HttpStatus.NOT_FOUND);
    }
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>> getProductByCategoryName(@PathVariable String categoryName){
        List<Product> p = productService.getProductByCategoryName(categoryName);
        return new ResponseEntity<>(p,HttpStatus.OK);
        
       
    }


}
