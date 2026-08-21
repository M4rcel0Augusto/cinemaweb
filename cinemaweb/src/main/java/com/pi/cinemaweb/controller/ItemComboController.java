/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;


import com.pi.cinemaweb.data.ItemComboEntity;
import com.pi.cinemaweb.service.ItemComboService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author conve
 */
@RestController
@RequestMapping("/api/item-combo")
public class ItemComboController extends AbstractController<ItemComboEntity, Integer> {
    
    private final ItemComboService itemComboService;
    
    public ItemComboController(ItemComboService itemComboService){
        super(itemComboService);
        this.itemComboService=itemComboService;
    }

}

