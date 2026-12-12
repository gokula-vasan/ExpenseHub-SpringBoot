package com.expensehub;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@Service @Transactional
public class ExpenseService {
 private final ExpenseRepository expenses;private final UserRepository users;
 ExpenseService(ExpenseRepository expenses,UserRepository users){this.expenses=expenses;this.users=users;}
 private Expense find(Long uid,Long id){return expenses.findByIdAndUser_Id(id,uid).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Expense not found"));}
 private Dtos.ExpenseView view(Expense e){return new Dtos.ExpenseView(e.id,e.title,e.amount,e.category,e.expenseDate,e.description);}
 private void apply(Expense e,Dtos.ExpenseInput r){e.title=r.title().trim();e.amount=r.amount();e.category=r.category();e.expenseDate=r.expenseDate();e.description=r.description();}
 public List<Dtos.ExpenseView> list(Long uid){return expenses.findByUser_IdOrderByExpenseDateDescIdDesc(uid).stream().map(this::view).toList();}
 public Dtos.ExpenseView get(Long uid,Long id){return view(find(uid,id));}
 public Dtos.ExpenseView create(Long uid,Dtos.ExpenseInput r){Expense e=new Expense();e.user=users.findById(uid).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED));apply(e,r);return view(expenses.save(e));}
 public Dtos.ExpenseView update(Long uid,Long id,Dtos.ExpenseInput r){Expense e=find(uid,id);apply(e,r);return view(e);}
 public void delete(Long uid,Long id){expenses.delete(find(uid,id));}
 public Dtos.Summary summary(Long uid){var list=list(uid);return new Dtos.Summary(list.stream().map(Dtos.ExpenseView::amount).reduce(BigDecimal.ZERO,BigDecimal::add),list.size());}
}
