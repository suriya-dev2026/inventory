package com.inventory.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.inventory.inventory.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer>{
    boolean existsById(Integer id);
}
