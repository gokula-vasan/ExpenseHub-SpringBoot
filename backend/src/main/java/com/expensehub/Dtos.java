package com.expensehub;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Dtos {
 public record Register(@NotBlank @Size(max=100) String name,@NotBlank @Email @Size(max=254) String email,@NotBlank @Size(min=8,max=72) String password){}
 public record Login(@NotBlank @Email String email,@NotBlank String password){}
 public record UserView(Long id,String name,String email){}
 public record LoginResult(String token,String tokenType,UserView user){}
 public record ExpenseInput(@NotBlank @Size(max=120) String title,@NotNull @DecimalMin("0.01") @Digits(integer=8,fraction=2) BigDecimal amount,@NotBlank @Pattern(regexp="Food|Travel|Education|Shopping|Bills|Other") String category,@NotNull LocalDate expenseDate,@Size(max=500) String description){}
 public record ExpenseView(Long id,String title,BigDecimal amount,String category,LocalDate expenseDate,String description){}
 public record Summary(BigDecimal totalExpenses,long totalTransactions){}
}
