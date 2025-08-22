package com.project.expenseapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Timer;

@Entity
@Table(name = "user_entity")
@Data
public class UserEntity  implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @NotBlank(message = "Name should not be blank")
    private String name;

    @Column(unique = true)
    private String email;

    @Size(min = 8,message = "password  should be of 8 length")
    private String password;

    private Long age;

    @OneToMany(mappedBy = "user")
    List<ExpenseEntity> expenses = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    List<CategoryEntity> list;


    @Column(name = "created_at",nullable = false,updatable = false)
    @CreationTimestamp
    private Timestamp created_at;

    @Column(name = "updated_at",nullable = false)
    @UpdateTimestamp
    private Timestamp updated_at;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getUsername() {
        return email;
    }


}
