package com.expensehub;
import jakarta.persistence.*;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id;
 @Column(nullable=false,length=100) String name;
 @Column(nullable=false,unique=true,length=254) String email;
 @Column(nullable=false) String password;
 protected User(){}
 User(String name,String email,String password){this.name=name;this.email=email;this.password=password;}
}
