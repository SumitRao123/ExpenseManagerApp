package com.project.expenseapp.controller;

import com.project.expenseapp.entity.UserEntity;
import com.project.expenseapp.exception.UserNotFoundException;
import com.project.expenseapp.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;
    @Autowired
    PasswordEncoder passwordEncoder;


    @GetMapping("/get/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
         UserEntity userEntity = userService.readById(id);
         if(userEntity == null) throw new UserNotFoundException("User not found");

         return new ResponseEntity<>(userEntity,HttpStatus.FOUND);
    }
    @GetMapping("/login")
    public ResponseEntity<?> loggingUser(){
          String s = userService.getLogin();
          if(s.equals("")) return new ResponseEntity<>("No User found",HttpStatus.NOT_FOUND);
         return new ResponseEntity<>("Login Succesfull by " + s,HttpStatus.FOUND);
    }



    @PostMapping("/save")
    public ResponseEntity<?> saveUser(@Valid @RequestBody UserEntity userEntity){
         userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
         userService.createUser(userEntity);
         return new ResponseEntity<>(userEntity, HttpStatus.CREATED);
    }

   @PutMapping("/update/{id}")
    public  ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody UserEntity userEntity){
        UserEntity user = userService.readById(id);
        user.setName((userEntity.getName() == null) ?  user.getName() : userEntity
                .getName());
        user.setEmail((userEntity.getEmail() == null) ? user.getEmail() :  userEntity.getEmail());
        user.setAge((userEntity.getEmail() == null) ? user.getAge() : userEntity.getAge()) ;
        user.setPassword((userEntity.getPassword() == null) ? user.getPassword() : userEntity.getPassword());
        userService.createUser(user);
        return new ResponseEntity<>(user,HttpStatus
                .ACCEPTED);
   }
   @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        userService
                .removeUser(id);
        return new ResponseEntity<>(null,HttpStatus.NO_CONTENT);
   }


}
