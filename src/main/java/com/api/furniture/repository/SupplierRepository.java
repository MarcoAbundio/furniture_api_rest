package com.api.furniture.repository;

import com.api.furniture.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Integer> {
    
    Optional<Supplier> findByName(String name);
    
    @Query("SELECT s FROM Supplier s WHERE s.isActive = true")
    List<Supplier> findAllActiveSuppliers();
    
    @Query("SELECT s FROM Supplier s WHERE s.contactEmail = :email")
    Optional<Supplier> findByContactEmail(@Param("email") String email);
    
    @Query("SELECT s FROM Supplier s WHERE s.name LIKE %:name% AND s.isActive = true")
    List<Supplier> findByNameContaining(@Param("name") String name);
}