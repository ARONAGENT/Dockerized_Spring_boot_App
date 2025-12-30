package com.springJourneyMax.product_service.services;

import com.springJourneyMax.product_service.entity.ProductEntity;
import com.springJourneyMax.product_service.repositories.ProductRepositories;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepositories productRepositories;

    public void createPost(ProductEntity product) {
        productRepositories.save(product);
    }

    public List<ProductEntity> getAllProducts() {
        return productRepositories.findAll();
    }
}


