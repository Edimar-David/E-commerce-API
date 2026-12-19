package com.novastack.ecommerce.modules.auth.repository;

import com.novastack.ecommerce.modules.auth.model.PendingCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PendingCustomerRepository extends JpaRepository <PendingCustomer, Long>{
    PendingCustomer findByEmail(String email);

    boolean existsByEmail(String email);
}
