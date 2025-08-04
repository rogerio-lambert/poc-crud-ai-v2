package org.example.repository;

import org.example.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    /**
     * Checks if a customer with the given email exists.
     *
     * @param email the email to check
     * @return true if a customer with the email exists, false otherwise
     */
    boolean existsByEmail(String email);
    
    /**
     * Finds a customer by email.
     *
     * @param email the email to search for
     * @return an Optional containing the customer if found, or an empty Optional if not found
     */
    Optional<Customer> findByEmail(String email);
}