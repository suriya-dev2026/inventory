package com.inventory.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventory.inventory.model.Counter;

@Repository
public interface CounterRepository extends JpaRepository<Counter,Integer>{
    boolean existsByIdAndStatus(Integer id ,String status);
}
