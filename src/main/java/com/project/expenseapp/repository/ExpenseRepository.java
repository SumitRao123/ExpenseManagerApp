package com.project.expenseapp.repository;

import com.project.expenseapp.entity.ExpenseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.Optional;


@Repository
public interface ExpenseRepository extends JpaRepository<ExpenseEntity,Long> {

    Page<ExpenseEntity> findByCategory(String category, Pageable pageable);

    Page<ExpenseEntity> findByExpenseName(String name,Pageable pageable);



    Page<ExpenseEntity> findByDateBetween(Date startDate,Date endDate,Pageable pageable);

    Page<ExpenseEntity> findByUserId(Long id, Pageable pageable);


    Optional<ExpenseEntity> findByUserIdAndId(Long user_id,Long id);
}
