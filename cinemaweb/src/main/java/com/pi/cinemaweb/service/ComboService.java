/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.ComboEntity;
import com.pi.cinemaweb.data.ComboRepository;
import com.pi.cinemaweb.data.ItemComboEntity;
import com.pi.cinemaweb.data.ProductEntity;
import com.pi.cinemaweb.data.ProductRepository;
import com.pi.cinemaweb.dto.request.ComboRequest;
import com.pi.cinemaweb.dto.request.ItemComboRequest;
import com.pi.cinemaweb.dto.response.ComboResponse;
import com.pi.cinemaweb.dto.response.ItemComboResponse;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author conve
 */
@Service
public class ComboService extends AbstractService<ComboEntity, Integer>{
    
    private final ProductRepository productRepository;

    public ComboService(ComboRepository repository, ProductRepository productRepository) {

        super(repository);
        this.productRepository = productRepository;
    }
    
    public ComboEntity update(Integer comboId, ComboRequest request) {

    ComboEntity combo = searchById(comboId);

    if (combo == null) {
        return null;
    }

    combo.setName(request.getName());
    combo.setPrice(request.getPrice());

    return repository.save(combo);
}
    
    public ComboEntity create(ComboRequest request){
        
        ComboEntity combo = new ComboEntity();
        
        combo.setName(request.getName());
        combo.setPrice(request.getPrice());
        
        for(ItemComboRequest itemRequest : request.getItems()){
        
            ProductEntity product = productRepository.findById(itemRequest
                    .getProductId()).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
            
            
            
            combo.addProduct(product, itemRequest.getQuantity());
        }
        
        return repository.save(combo);
    
    }
    
    public ComboResponse toResponse(ComboEntity combo) {

    ComboResponse response = new ComboResponse();

    response.setId(combo.getId());
    response.setName(combo.getName());
    response.setPrice(combo.getPrice());
    response.setCost(combo.calculateCost());

    response.setItems(
        combo.getItems().stream()
                .map(this::toItemResponse).toList()
    );

    return response;
}
    
    private ItemComboResponse toItemResponse(ItemComboEntity item) {

    ProductEntity product = item.getProduct();

    ItemComboResponse response = new ItemComboResponse();

    response.setProductId(product.getId());
    response.setProductName(product.getProductName());
    response.setProductType(product.getProductType());
    response.setSize(product.getSize());
    response.setQuantity(item.getQuantity());
    response.setUnitCost(product.getUnitCost());

    return response;
}
    
    
    
}
