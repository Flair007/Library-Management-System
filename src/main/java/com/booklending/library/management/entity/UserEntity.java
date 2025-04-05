package com.booklending.library.management.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    private String username;

    private String password;

    public void setRoles(String roles) {
        this.roles = roles;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    private String roles; // comma-separated e.g., "ROLE_USER"

    public String getUsername() {
     return this.username;
    }

    public String getPassword() {
        return  this.password;
    }

    public String getRoles() {
        return this.roles;
    }

    // Getters and setters
}
