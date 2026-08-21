/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;

import com.pi.cinemaweb.data.ScreeningEntity;

import com.pi.cinemaweb.service.ScreeningService;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author conve
 */

@RestController
@RequestMapping("/api/screening")
public class ScreeningController extends AbstractController<ScreeningEntity, Integer>{
    
    private final ScreeningService screeningService;
    
    public ScreeningController(ScreeningService screeningService){
        super(screeningService);
        this.screeningService= screeningService;
        
    
    }
    
    @GetMapping("/list")
    public ResponseEntity<List<ScreeningEntity>> getScreenings(@RequestParam(defaultValue = "false") boolean upcoming) {
        List<ScreeningEntity> screenings = screeningService.list(upcoming);
        return ResponseEntity.ok(screenings);
    }
    
    //Necessário para evitar conflito nos POSTs
    @Override
    @PostMapping
    public ResponseEntity<ScreeningEntity> save(@RequestBody ScreeningEntity screening) {
        ScreeningEntity created = screeningService.create(screening);
        if (created == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(created);
    }
    
    @GetMapping("/sale")
    public ResponseEntity<List<ScreeningEntity>> getScreeningsForSale() {

        return ResponseEntity.ok(
            screeningService.listAvailableForSale()
        );
}
    
    

    
}
