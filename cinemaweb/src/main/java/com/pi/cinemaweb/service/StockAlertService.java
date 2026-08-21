/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.ProductEntity;
import com.pi.cinemaweb.data.ProductRepository;
import com.pi.cinemaweb.data.StockAlertEntity;
import com.pi.cinemaweb.data.StockAlertRepository;
import com.pi.cinemaweb.dto.request.StockAlertRequest;
import com.pi.cinemaweb.dto.response.StockAlertResponse;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 *
 * @author conve
 */
@Service
public class StockAlertService extends AbstractService<StockAlertEntity, Integer>{
    
    private final StockAlertRepository repository;
    private final ProductRepository productRepository;
    
    public StockAlertService(StockAlertRepository repository, ProductRepository productRepository){
        super(repository);
        this.productRepository= productRepository;
        this.repository=repository;
    }
    
    private boolean isBelowMinimum( StockAlertEntity alert){
    
        return alert.getProduct().getQuantityInstock()<alert.getMinimumQuantity();
    
    }
    
    public StockAlertEntity update(Integer alertId, StockAlertEntity alertRequest){
    
        StockAlertEntity alert = searchById(alertId);
        
        if(alert==null){
            return null;        
        }
        
        alert.setMinimumQuantity(alertRequest.getMinimumQuantity());
         alert.setBelowMinimum(isBelowMinimum(alert));
    
        return repository.save(alert);
    }
    
    public void checkProduct(Integer productId){
    
        Optional<StockAlertEntity> optionalAlert =repository.findByProductId(productId);
    
        if(optionalAlert.isEmpty()){
            
            return;
        
        }
        StockAlertEntity alert= optionalAlert.get();
        
         alert.setBelowMinimum(isBelowMinimum(alert));
        
        repository.save(alert);
    }
    
    
    public StockAlertEntity create(StockAlertRequest request){
        
        
        Optional<StockAlertEntity> existingAlert =
            repository.findByProductId(request.getProductId());

    if (existingAlert.isPresent()) {
        throw new IllegalArgumentException(
                "Este produto já possui um alerta de estoque."
        );
    }
        
        ProductEntity product = productRepository
            .findById(request.getProductId())
            .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));
        
        StockAlertEntity alert = new StockAlertEntity();
        
        alert.setProduct(product);
        alert.setMinimumQuantity(request.getMinimumQuantity());
        
         alert.setBelowMinimum(isBelowMinimum(alert));
         
         return repository.save(alert);
    
    }
    
    public StockAlertResponse toResponse(StockAlertEntity alert) {

        StockAlertResponse response = new StockAlertResponse();

        response.setId(alert.getId());
        response.setProductId(alert.getProduct().getId());
        response.setMinimumQuantity(alert.getMinimumQuantity());
        response.setBelowMinimum(alert.isBelowMinimum());

        return response;
    }
    

    
}
