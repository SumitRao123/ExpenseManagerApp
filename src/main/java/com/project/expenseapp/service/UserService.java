package com.project.expenseapp.service;

import com.project.expenseapp.entity.UserEntity;
import com.project.expenseapp.exception.ItemAlreadyExistException;
import com.project.expenseapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    UserRepository userRepository;



    public void createUser(UserEntity userEntity){
        if(userRepository.existsByEmail(userEntity.getEmail())) throw new ItemAlreadyExistException("User Already Exist");

        userRepository.save(userEntity);
    }

    public UserEntity readById(Long id){
        return userRepository.findById(id).orElse(null);
    }

    public void removeUser(Long id){
        userRepository.deleteById(id);
    }
    public  String getLogin(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication.isAuthenticated()){
             return authentication.getName();
        }
        return "";
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElseThrow();
    }

    public UserEntity getUserByUsername(String username){
        return userRepository.findByEmail(username).orElseThrow();
    }



}
