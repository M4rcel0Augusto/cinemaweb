/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.ItemComboEntity;
import com.pi.cinemaweb.data.ItemComboRepository;

import org.springframework.stereotype.Service;

/**
 *
 * @author conve
 */
@Service
public class ItemComboService extends AbstractService<ItemComboEntity, Integer> {
    
    public ItemComboService(ItemComboRepository repository) {
        super(repository);
    }
    
    
    public ItemComboEntity update(Integer itemId, ItemComboEntity itemRequest ){
    
        ItemComboEntity item = searchById(itemId);
        
        if(item!=null){
            item.setProduct(itemRequest.getProduct());
            item.setQuantity(itemRequest.getQuantity());
            
            return repository.save(item);
            
        
        }
        return null;
    }

    
}
