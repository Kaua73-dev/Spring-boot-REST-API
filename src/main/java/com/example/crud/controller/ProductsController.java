package com.example.crud.controller;


import com.example.crud.model.Products;
import com.example.crud.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductsController {

    private final ProductService productService;


    public ProductsController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Products createProducts(@RequestBody Products products){
        return productService.createProduct(products);
    }

    @GetMapping
    public List<Products> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Products getProductsById(@PathVariable Integer id){
        return productService.getProductById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteProductById(@PathVariable Integer id){
        productService.deleteProductById(id);
    }

    @PutMapping("/{id}")
    public Products updateProductById(@PathVariable Integer id, @RequestBody Products products){
        return productService.updateProductById(id, products);
    }

}
