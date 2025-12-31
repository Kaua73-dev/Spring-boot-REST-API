package com.example.crud.service;


import com.example.crud.model.Products;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.example.crud.repository.ProductsRepository;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductsRepository productsRepository;

    public ProductService(ProductsRepository productsRepository) {
        this.productsRepository = productsRepository;
    }


    public Products createProduct(Products products){
        return productsRepository.save(products);
    }

    public List<Products> getAllProducts(){
        return productsRepository.findAll();
    }

    public Products getProductById(Integer id){
        return productsRepository.findById(id).orElseThrow(() ->
              new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found")
                );
    }

    public void deleteProductById(Integer id){
        Products products = getProductById(id);
        productsRepository.delete(products);
    }

    public Products updateProductById(Integer id, Products newProducts){
        Products products = getProductById(id);

        if(newProducts.getName() != null){
            products.setName(newProducts.getName());
        }

        if(newProducts.getPrice() != null){
            products.setPrice(products.getPrice());
        }

        return productsRepository.save(products);
    }

}
