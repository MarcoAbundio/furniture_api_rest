package com.api.furniture.repository;

import com.api.furniture.model.ProductDimensions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductDimensionsRepository extends JpaRepository<ProductDimensions, Integer> {
    
    Optional<ProductDimensions> findByProductId(Integer productId);
    
    @Query("SELECT pd FROM ProductDimensions pd WHERE pd.product.id IN :productIds")
    List<ProductDimensions> findByProductIds(@Param("productIds") List<Integer> productIds);
    
    @Query("SELECT pd FROM ProductDimensions pd WHERE pd.lengthCm BETWEEN :minLength AND :maxLength " +
           "AND pd.widthCm BETWEEN :minWidth AND :maxWidth " +
           "AND pd.heightCm BETWEEN :minHeight AND :maxHeight")
    List<ProductDimensions> findByDimensionsRange(@Param("minLength") Double minLength,
                                                 @Param("maxLength") Double maxLength,
                                                 @Param("minWidth") Double minWidth,
                                                 @Param("maxWidth") Double maxWidth,
                                                 @Param("minHeight") Double minHeight,
                                                 @Param("maxHeight") Double maxHeight);
}