package com.fidelity.banking.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    // BigDecimal is used for financial precision to avoid rounding errors
    private BigDecimal balance;

    // Default Constructor
    public Account() {}

    // Getters and Setters (Recruiters look for these)
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}