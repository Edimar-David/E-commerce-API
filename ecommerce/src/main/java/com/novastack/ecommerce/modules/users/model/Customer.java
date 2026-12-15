package com.novastack.ecommerce.modules.users.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
public class Customer extends User {

    private String cpf;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public Customer(String name, String email, String password, String phone) {
        super(name, email, password, phone);
    }

    public Customer() {
        super();
    }
}
