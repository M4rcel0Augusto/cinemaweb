/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;

import com.pi.cinemaweb.data.StockAlertEntity;
import com.pi.cinemaweb.dto.request.StockAlertRequest;
import com.pi.cinemaweb.dto.response.StockAlertResponse;
import com.pi.cinemaweb.service.StockAlertService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stock-alert")
public class StockAlertController extends AbstractController<StockAlertEntity, Integer>{
    
    private final StockAlertService alertService;
    
    public StockAlertController(StockAlertService alertService){
        super(alertService);
        this.alertService= alertService;
    }
    
    @PostMapping("/define")
    public ResponseEntity<StockAlertEntity> create(@RequestBody StockAlertRequest request){
    
        StockAlertEntity alert = alertService.create(request);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(alert);
    
    
    }
    
    
    @PutMapping("/{id}")
    public ResponseEntity<StockAlertEntity> update(@PathVariable Integer id, @RequestBody StockAlertEntity alert) {

        StockAlertEntity alertUp = alertService.update(id, alert);

        if (alertUp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(alertUp);
}
    
    @GetMapping("/search")
    public List<StockAlertResponse> findAll() {

        return alertService.listAll()
                .stream()
                .map(alertService::toResponse)
                .toList();
    }

    
}

