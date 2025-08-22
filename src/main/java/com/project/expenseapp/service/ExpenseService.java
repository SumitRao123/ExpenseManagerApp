package com.project.expenseapp.service;

import com.project.expenseapp.entity.ExpenseEntity;
import com.project.expenseapp.repository.ExpenseRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.sql.Date;
import  java.util.*;

@Service
public class ExpenseService {
     @Autowired
    ExpenseRepository expenseRepository;
    @Autowired
    UserService userService;

    @Autowired
    CategoryService categoryService;

     public List<ExpenseEntity> getAll(Pageable pageable) {
         Page<ExpenseEntity>page = expenseRepository
                 .findAll(pageable);
         return page.toList();
     }

     public ExpenseEntity getExpenseById(Long id){
         return expenseRepository
                 .findById(id).orElse(null);
     }
     @Transactional
     public boolean deleteExpenseById(Long id){
          expenseRepository.deleteById(id);

          return true;
     }

     public ExpenseEntity saveExpense(ExpenseEntity expenseEntity){
         expenseEntity.setUser(userService.getUserByUsername(userService.getLogin()));
          return  expenseRepository.save(expenseEntity);
     }

     public List<ExpenseEntity> getByCategory(String category,Pageable pageable){
          return expenseRepository.findByCategory(category,pageable).toList();
     }

     public List<ExpenseEntity> getByName(String name,Pageable pageable){
          return expenseRepository.findByExpenseName(name,pageable).toList();
     }

     public List<ExpenseEntity> getByDate(Date startdate,Date endDate,Pageable pageable){
         return expenseRepository.findByDateBetween(
                 startdate,endDate,pageable).toList();
     }

     public Page<ExpenseEntity> getByUserLoginId(Long id,Pageable pageable){
             return expenseRepository.findByUserId(id,pageable);
     }

     public ExpenseEntity getExpenseByUserAndExpId(Long user_id,Long id){
          return expenseRepository.findByUserIdAndId(user_id,id).orElseThrow();
     }
     @Transactional
     public void deleteExpenseByUserId(Long user_id,Long id){
         ExpenseEntity expenseEntity = expenseRepository.findByUserIdAndId(user_id,id).orElseThrow();
         expenseRepository.delete(expenseEntity);

     }

     public ExpenseEntity updateExpenseByUserId(Long user_id,Long id,ExpenseEntity expenseEntity1){
         ExpenseEntity expenseEntity = expenseRepository.findByUserIdAndId(user_id,id).orElseThrow();

         expenseEntity.setExpenseName(expenseEntity1.getExpenseName() == null ?
                 expenseEntity.getExpenseName() : expenseEntity1.getExpenseName());
         expenseEntity.setDate(expenseEntity1.getDate() == null ?
                   expenseEntity.getDate() : expenseEntity1.getDate());
         expenseEntity.setAmount(expenseEntity1.getAmount() == null ? expenseEntity.getAmount() : expenseEntity1.getAmount());
         expenseEntity.setCategory(expenseEntity1.getCategory() == null ? expenseEntity.getCategory() :
                                   expenseEntity1.getCategory());
         expenseEntity.setDescription(expenseEntity1.getDescription()== null ? expenseEntity.getDescription() :
                                   expenseEntity1.getDescription());

         return expenseEntity;
     }
}
