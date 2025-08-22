package com.project.expenseapp.service;

import com.project.expenseapp.entity.CategoryEntity;
import com.project.expenseapp.entity.UserEntity;
import com.project.expenseapp.exception.ItemAlreadyExistException;
import com.project.expenseapp.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository categoryRepository;
    @Autowired
    UserService userService;;

    public String saveCategory(CategoryEntity category){
        UserEntity user= userService.getUserByUsername(userService.getLogin());
        if(categoryRepository.existsByNameAndUserId(category.getName(),user.getId())){
            throw  new ItemAlreadyExistException("Category Already added");
        }
        category.setUser(userService.getUserByUsername(userService.getLogin()));
        categoryRepository.save(category);
        return "User saved Succesfully";

    }

    public List<CategoryEntity> getAllCategories(){
        return categoryRepository.findAll();
    }
    public CategoryEntity getCategoryByUserId( String categoryId){
        UserEntity user = userService.getUserByUsername(userService.getLogin());

        return categoryRepository.findByUserIdAndCategoryId(user.getId(),categoryId).orElseThrow();
    }

    @Transactional
    public void deleteByCategoryId(String categoryId){
        CategoryEntity category = getCategoryByUserId(categoryId);
        categoryRepository.delete(category);
    }
}
