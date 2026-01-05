package com.example.sb_jpa_data_access;

import org.springframework.data.repository.CrudRepository;
import java.util.List;
import java.util.Optional;

// Spring Data JPA Repository interface
// provides database access for Customer entities

// CrudRepository requires specifying an entity type to manage (Customer) and id type of the entity (Long)
// by extending CrudRepository, CustomerRepository inherits many methods for working with Customer persistence:
    // save(Customer) - create or update
    // findAll() - get all customers
    // findById() - find by ID
    // delete(Customer) - delete a customer
    // count() - count total customers
    // and more
public interface CustomerRepository extends CrudRepository<Customer, Long> {
    
    // custom query method
    List<Customer> findByLastName(String lastName);

    // built-in query method
    Optional<Customer> findById(Long id);
}
