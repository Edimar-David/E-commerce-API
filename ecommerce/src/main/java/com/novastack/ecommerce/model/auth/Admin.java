package com.novastack.ecommerce.model.auth;

import jakarta.persistence.Entity;

@Entity
public class Admin extends User{

    public Admin(String name, String email, String password, String phone) {
        super(name, email, password, phone);
    }

    public Admin() {
    }
}
