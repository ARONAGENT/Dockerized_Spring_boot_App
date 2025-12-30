package com.springJourneyMax.product_service.controller;

import com.springJourneyMax.product_service.entity.ProductEntity;
import com.springJourneyMax.product_service.services.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@Slf4j
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public String createPost(@RequestBody ProductEntity product){
        log.info("create Product Method called");
        productService.createPost(product);
        return "created Post Successfully with id : "+product.getId();
    }

    @GetMapping
    public List<ProductEntity> getAllProducts(){
        log.info("get all Products Method called");
        return productService.getAllProducts();
    }
}
