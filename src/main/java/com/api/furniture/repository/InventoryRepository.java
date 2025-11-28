package com.api.furniture.repository;

import com.api.furniture.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Integer> {
    
    Optional<Inventory> findByProductId(Integer productId);
    
    @Query("SELECT i FROM Inventory i WHERE i.quantityAvailable <= i.minimumStockLevel")
    List<Inventory> findLowStockItems();
    
    @Query("SELECT i FROM Inventory i WHERE i.quantityAvailable = 0")
    List<Inventory> findOutOfStockItems();
    
    @Query("SELECT i FROM Inventory i WHERE i.product.id IN :productIds")
    List<Inventory> findByProductIds(@Param("productIds") List<Integer> productIds);
    
    @Query("SELECT i FROM Inventory i WHERE i.quantityAvailable > 0 AND i.product.isActive = true")
    List<Inventory> findAvailableStock();
    
    @Query("UPDATE Inventory i SET i.quantityAvailable = i.quantityAvailable - :quantity " +
           "WHERE i.product.id = :productId AND i.quantityAvailable >= :quantity")
    void decreaseStock(@Param("productId") Integer productId, @Param("quantity") Integer quantity);
}