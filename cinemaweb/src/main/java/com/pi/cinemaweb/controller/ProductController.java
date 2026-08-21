/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;

import com.pi.cinemaweb.data.ProductEntity;

import com.pi.cinemaweb.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author conve
 */

@RestController
@RequestMapping("/api/product")
public class ProductController extends AbstractController<ProductEntity, Integer>{

    private final ProductService productService;
    
    public ProductController(ProductService productService){
        
        super(productService);
        this.productService=productService;
    
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ProductEntity>update(@PathVariable Integer id, @RequestBody ProductEntity product){
        
        ProductEntity productUp =productService.update(id, product);
        
        if(productUp==null){
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(productUp);
    
    }
    
   
}
