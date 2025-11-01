package com.example.partc;
import javax.persistence.*;
@Entity
@Table(name="accounts")
public class Account {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String owner;
    private double balance;
    public Account() {}
    public Account(String owner, double balance){ this.owner = owner; this.balance = balance; }
    public Long getId(){ return id; }
    public String getOwner(){ return owner; }
    public double getBalance(){ return balance; }
    public void setBalance(double b){ this.balance = b; }
    @Override public String toString(){ return "Account[id="+id+", owner="+owner+", balance="+balance+"]"; }
}
