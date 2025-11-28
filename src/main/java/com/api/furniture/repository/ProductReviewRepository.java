package com.api.furniture.repository;

import com.api.furniture.model.ProductReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductReviewRepository extends JpaRepository<ProductReview, Integer> {
    
    List<ProductReview> findByProductId(Integer productId);

    
    @Query("SELECT pr FROM ProductReview pr WHERE pr.product.id = :productId ORDER BY pr.createdAt DESC")
    List<ProductReview> findByProductIdOrderByDateDesc(@Param("productId") Integer productId);
    
    @Query("SELECT AVG(pr.rating) FROM ProductReview pr WHERE pr.product.id = :productId")
    Double getAverageRatingByProductId(@Param("productId") Integer productId);
    
    @Query("SELECT COUNT(pr) FROM ProductReview pr WHERE pr.product.id = :productId")
    Long countByProductId(@Param("productId") Integer productId);
    
    @Query("SELECT pr FROM ProductReview pr WHERE pr.rating >= :minRating")
    List<ProductReview> findByRatingGreaterThanEqual(@Param("minRating") Integer minRating);
    
    @Query("SELECT pr.product.id, AVG(pr.rating) FROM ProductReview pr " +
           "GROUP BY pr.product.id HAVING AVG(pr.rating) >= :minRating")
    List<Object[]> findProductsWithAverageRatingAbove(@Param("minRating") Double minRating);
}