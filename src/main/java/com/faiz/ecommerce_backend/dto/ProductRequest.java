package com.faiz.ecommerce_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class ProductRequest {
    @NotBlank
    private String name;

    @NotNull
    private String description;

    @Positive
    @NotNull
    private Double price;

    @PositiveOrZero
    @NotNull
    private Integer stock;

    public ProductRequest() {

    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price){
        this.price=price;
    }

    public Integer getStock(){
        return stock;
    }
    public void setStock(Integer stock){
        this.stock=stock;
    }
}

