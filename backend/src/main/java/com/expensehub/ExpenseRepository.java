package com.expensehub;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ExpenseRepository extends JpaRepository<Expense,Long>{List<Expense> findByUser_IdOrderByExpenseDateDescIdDesc(Long userId); Optional<Expense> findByIdAndUser_Id(Long id,Long userId);}
