/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;

import com.pi.cinemaweb.data.SaleEntity;
import com.pi.cinemaweb.dto.request.SaleRequest;

import com.pi.cinemaweb.service.SaleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author conve
 */

@RestController
@RequestMapping("/api/sale")
public class SaleController extends AbstractController<SaleEntity, Integer> {
    
    private final SaleService saleService;
    
    public SaleController(SaleService saleService) {
        super(saleService);
        this.saleService=saleService;
    }
    

    @PostMapping("/create")
    public ResponseEntity<SaleEntity> create(@RequestBody SaleRequest request){
    
        SaleEntity sale= saleService.create(request);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(sale);
    
    }
}
