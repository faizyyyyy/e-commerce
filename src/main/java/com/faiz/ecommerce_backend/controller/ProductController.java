package com.faiz.ecommerce_backend.controller;

import com.faiz.ecommerce_backend.entity.Product;
import com.faiz.ecommerce_backend.repository.ProductRepository;
import com.faiz.ecommerce_backend.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.faiz.ecommerce_backend.dto.ProductRequest;
import com.faiz.ecommerce_backend.dto.ProductResponse;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final ProductRepository productRepository;

    public ProductController (ProductService productService, ProductRepository productRepository){
        this.productService=productService;
        this.productRepository = productRepository;
    }

    @PostMapping
    public ProductResponse createProduct(@Valid @RequestBody ProductRequest request){
        return productService.createProduct(request);
    }

    @GetMapping
    public List<ProductResponse> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable Long id){

        return productService.getProductById(id);
    }

    @PutMapping("/{id}")
    public ProductResponse updateProduct(@PathVariable Long id,@RequestBody ProductRequest request){
        return productService.updateProduct(id,request);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return "product deleted successfully";
    }
}
