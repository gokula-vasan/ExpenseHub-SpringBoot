package com.expensehub;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="expenses")
public class Expense {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id;
 @Column(nullable=false,length=120) String title;
 @Column(nullable=false,precision=10,scale=2) BigDecimal amount;
 @Column(nullable=false,length=30) String category;
 @Column(nullable=false) LocalDate expenseDate;
 @Column(length=500) String description;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id",nullable=false) User user;
 protected Expense(){}
}
