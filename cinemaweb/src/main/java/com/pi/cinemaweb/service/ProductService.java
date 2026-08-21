/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.ProductEntity;
import com.pi.cinemaweb.data.ProductRepository;
import org.springframework.stereotype.Service;

/**
 *
 * @author conve
 */

@Service
public class ProductService extends AbstractService<ProductEntity, Integer>{
    
    private final StockAlertService stockAlertService;
    
    public ProductService(ProductRepository repository, StockAlertService stockAlertService){
        super(repository);
        this.stockAlertService=stockAlertService;
    
    }
    
    public ProductEntity update(Integer productId, ProductEntity productRequest){
        
        ProductEntity product = searchById(productId);
        
        if(product!=null){
            product.setProductName(productRequest.getProductName());
            product.setProductType(productRequest.getProductType());
            product.setQuantityInstock(productRequest.getQuantityInstock());
            product.setSize(productRequest.getSize());
            product.setUnitCost(productRequest.getUnitCost());
            product.setUnitPrice(productRequest.getUnitPrice());
            
            //alert
            stockAlertService.checkProduct(productId);
           
            return repository.save(product);
        
        }
        
        return null;
    
    }
    
    
    

    
}


