package com.faiz.ecommerce_backend.service;

import com.faiz.ecommerce_backend.entity.Product;
import com.faiz.ecommerce_backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import javax.print.attribute.standard.PageRanges;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository= productRepository;
    }

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){
        return productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not Found"));
    }

    public Product updateProduct(Long id, Product updatedProduct){
        Product product=productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not Found"));

        product.setName(updatedProduct.getName());
        product.setDescription(updatedProduct.getDescription());
        product.setStock(updatedProduct.getStock());
        product.setPrice(updatedProduct.getPrice());

        return productRepository.save(product);
    }

    public void deleteProduct(Long id){
        Product product=productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product Not Found"));
        productRepository.delete(product);
    }
}
