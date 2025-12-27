package com.examly.springapp.service;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;

import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryService {
    @Autowired
    CategoryRepo categoryRepo;

    public Category saveCategory(Category category){
        return categoryRepo.save(category);
    }
    public List<Category> getAllCategories(){
        return categoryRepo.findAll();
    }
    public Category getCatergoryById(long categoryId){
        return categoryRepo.findById(categoryId).orElse(null);
    }
    public boolean deleteCategory(long categoryId){
        if(categoryRepo.existsById(categoryId)){
            categoryRepo.deleteById(categoryId);
            return true;
        }
        return false;
    }
    public Page<Category> paginateByOffsetPageSize(int page, int size){
        Pageable pageable = PageRequest.of(page,size);
        return categoryRepo.findAll(pageable);

    }
    public Category updateCategory(long categoryId, Category category){
        Optional<Category> existing = categoryRepo.findById(categoryId);
        if(existing.isPresent()){
            Category c = existing.get();
            c.setCategoryName(category.getCategoryName());
            return categoryRepo.save(c);
        }
        return null;
    }
}
