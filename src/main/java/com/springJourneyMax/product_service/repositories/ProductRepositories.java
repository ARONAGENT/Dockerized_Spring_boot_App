package com.springJourneyMax.product_service.repositories;

import com.springJourneyMax.product_service.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepositories extends JpaRepository<ProductEntity,Long> {
}
