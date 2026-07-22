package com.faiz.ecommerce_backend.service;

import com.faiz.ecommerce_backend.dto.ProductResponse;
import com.faiz.ecommerce_backend.entity.Product;
import com.faiz.ecommerce_backend.repository.ProductRepository;
import org.springframework.stereotype.Service;
import com.faiz.ecommerce_backend.dto.ProductResponse;
import com.faiz.ecommerce_backend.dto.ProductRequest;

import javax.print.attribute.standard.PageRanges;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository= productRepository;
    }

    public ProductResponse createProduct(ProductRequest request){
        Product product = new Product();

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());

        Product savedProduct = productRepository.save(product);

        return helper(savedProduct);
    }

    public List<ProductResponse> getAllProducts(){
        List<Product> products = productRepository.findAll();
        List<ProductResponse> responses = new ArrayList<>();
        for(int i=0;i< products.size();i++){
            Product product = products.get(i);



            responses.add(helper(product));
        }
        return responses;
    }

    public ProductResponse getProductById(Long id){
        Product product= productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not Found"));

        return helper(product);
    }

    public ProductResponse updateProduct(Long id, ProductRequest request){
        Product product=productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not Found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setStock(request.getStock());
        product.setPrice(request.getPrice());

        Product updatedProduct= productRepository.save(product);
        return helper(updatedProduct);
    }

    public void deleteProduct(Long id){
        Product product=productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product Not Found"));
        productRepository.delete(product);
    }

    private ProductResponse helper(Product product){
        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setDescription(product.getDescription());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setStock(product.getStock());

        return response;
    }
}
