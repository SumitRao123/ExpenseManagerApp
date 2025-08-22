package com.project.expenseapp.controller;

import com.project.expenseapp.entity.ExpenseEntity;

import com.project.expenseapp.entity.UserEntity;
import com.project.expenseapp.exception.ExpenseNotFoundException;
import com.project.expenseapp.exception.MethodArgumentMismatchException;
import com.project.expenseapp.service.ExpenseService;
import com.project.expenseapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.sql.Date;
import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseController {

    @Autowired
    ExpenseService expenseService;



    @GetMapping("/getAll")
    public List<ExpenseEntity> getAll(Pageable pageable){
         return expenseService.getAll(pageable);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        ExpenseEntity expenseEntity = expenseService.getExpenseById(id);
        if(expenseEntity == null) throw new ExpenseNotFoundException("No Expense found");
        return ResponseEntity.ok(expenseEntity);
    }
    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category,Pageable pageable){
        return new ResponseEntity<>(expenseService.getByCategory(category,pageable), HttpStatus.FOUND);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name,Pageable pageable){
         List<ExpenseEntity> expenseEntity = expenseService.getByName(name,pageable);
         if(expenseEntity.isEmpty()){
            throw new MethodArgumentMismatchException("Method Argument Mismatch");
         }
         return new ResponseEntity<>(expenseEntity,HttpStatus.FOUND);
    }
    @GetMapping("user/{user_id}")
    public ResponseEntity<?> getByUserId(@PathVariable Long user_id,Pageable pageable){
        List<ExpenseEntity>expenseEntity= expenseService.getByUserLoginId(user_id,pageable).toList();
        return new ResponseEntity<>(expenseEntity,HttpStatus.FOUND);
    }
    @GetMapping("/date")
    public ResponseEntity<?> getByDate(@RequestParam(required = false)Date startdate,@RequestParam(required = false)Date enddate,Pageable pageable){
        List<ExpenseEntity>expenseEntity = expenseService.getByDate(startdate,enddate,pageable);
        return new ResponseEntity<>(expenseEntity,HttpStatus.FOUND);
    }

    @GetMapping("/uId/eId")
    public ResponseEntity<?> getByUserAndExpenseId(@RequestParam(name = "user_id")Long user_id,@RequestParam(name = "id")Long id){
        return new ResponseEntity<>(expenseService.getExpenseByUserAndExpId(user_id,id),HttpStatus.FOUND);
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveExpense(@RequestBody ExpenseEntity expenseEntity){
        ExpenseEntity expenseEntity1 =   expenseService.saveExpense(expenseEntity);
        return ResponseEntity.status(201).body(expenseEntity1);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id){
        expenseService.deleteExpenseById(id);

        return ResponseEntity.status(204).body("Expense Deleted Successfully");
    }
    @DeleteMapping("/del")
    public ResponseEntity<?> deleteExpenseOfUser(@RequestParam(name = "user_id")Long user_id,@RequestParam(name="id")Long id){

        expenseService.deleteExpenseByUserId(user_id,id);
        return new ResponseEntity<>("Expense deleted!!",HttpStatus.ACCEPTED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateExpenseById(@RequestBody ExpenseEntity expenseEntity,@PathVariable Long id){
          ExpenseEntity expenseEntity1 = expenseService.getExpenseById(id);
          expenseEntity1.setExpenseName((expenseEntity.getExpenseName() == null) ? expenseEntity1.getExpenseName() : expenseEntity.getExpenseName());
          expenseEntity1.setDescription((expenseEntity.getDescription() == null) ? expenseEntity1.getDescription() : expenseEntity.getDescription());
          expenseEntity1.setAmount((expenseEntity.getAmount() == null) ? expenseEntity1.getAmount() : expenseEntity.getAmount());
          expenseEntity1.setDate((expenseEntity.getDate() == null) ? expenseEntity1.getDate() : expenseEntity1.getDate());
          expenseEntity1.setCategory((expenseEntity.getCategory() == null) ? expenseEntity1.getCategory() : expenseEntity.getCategory());
          ExpenseEntity expenseEntity2 = expenseService.saveExpense(expenseEntity1);
          return ResponseEntity.accepted().body(expenseEntity2);
    }
    @PutMapping("/update")
    public ResponseEntity<?> updateExpenseByUserId(@RequestParam(name = "user_id")Long user_id,@RequestParam(name = "id")Long id,@RequestBody ExpenseEntity expenseEntity){
         ExpenseEntity expenseEntity1 = expenseService.updateExpenseByUserId(user_id, id, expenseEntity);
         return new ResponseEntity<>(expenseEntity1,HttpStatus.ACCEPTED);
    }








}
