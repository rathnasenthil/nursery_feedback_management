package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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

import com.examly.springapp.model.Category;

import com.examly.springapp.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class CategoryController {
    @Autowired
    CategoryService categoryService;
    @PostMapping("/categories")
    public ResponseEntity<Category> saveCategory(@Valid @RequestBody Category category){
        Category cat = categoryService.saveCategory(category);
        if(cat!=null){
            return new ResponseEntity<>(cat,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories(){
        List<Category> cats = categoryService.getAllCategories();
        if(!cats.isEmpty()){
            return new ResponseEntity<>(cats,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }
    @GetMapping("/categories/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable long id){
        Category cat = categoryService.getCatergoryById(id);
        if(cat!=null){
            return new ResponseEntity<>(cat,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/categories/{id}")
    public ResponseEntity<Boolean> deleteCategory(@PathVariable("id") int categoryId){
        boolean deleted = categoryService.deleteCategory(categoryId);
        return new ResponseEntity<>(deleted,HttpStatus.OK);
    }
    @GetMapping("/categories/page/{page}/{size}")
    public ResponseEntity<Page<Category>> paginateByOffsetPageSize(@PathVariable int page, @PathVariable int size){
        Page<Category> cats = categoryService.paginateByOffsetPageSize(page,size);
        
            return new ResponseEntity<>(cats,HttpStatus.OK);
        
        

    }
    @PutMapping("/categories/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable long id, @RequestBody Category category){
        Category updated = categoryService.updateCategory(id,category);
        if(updated!=null){
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    


}
