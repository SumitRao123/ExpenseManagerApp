package com.project.expenseapp.controller;

import com.project.expenseapp.entity.CategoryEntity;
import com.project.expenseapp.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllCategories(){
         return new ResponseEntity<>(categoryService.getAllCategories(),HttpStatus.ACCEPTED);
    }

    @GetMapping("/categoryId")
    public ResponseEntity<?> getSingleCategory(@RequestParam(name = "categoryId") String categoryId){
        return new ResponseEntity<>(categoryService.getCategoryByUserId(categoryId),HttpStatus.ACCEPTED);
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveCategory(@RequestBody CategoryEntity category){
        categoryService.saveCategory(category);
        return new ResponseEntity<>("Category Added!!", HttpStatus.CREATED);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteCategory(@RequestParam(name = "categoryId") String categoryId){
        categoryService.deleteByCategoryId(categoryId);

        return new ResponseEntity<>("User Deleted Succesfully",HttpStatus.OK);
    }

}
