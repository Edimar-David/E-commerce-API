package com.novastack.ecommerce.modules.auth.repository;

import com.novastack.ecommerce.modules.auth.model.PendingUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PendingUserRepository extends JpaRepository <PendingUser, Long>{
    PendingUser findByEmail(String email);

    boolean existsByEmail(String email);
}
