package com.inventory.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventory.inventory.model.Supplier;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier,Integer>{
    boolean existsByIdAndStatus(Integer id,String status);
}
