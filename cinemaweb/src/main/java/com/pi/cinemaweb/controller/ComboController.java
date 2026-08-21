/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;

import com.pi.cinemaweb.data.ComboEntity;
import com.pi.cinemaweb.dto.request.ComboRequest;
import com.pi.cinemaweb.dto.response.ComboResponse;

import com.pi.cinemaweb.service.ComboService;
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

/**
 *
 * @author conve
 */
@RestController
@RequestMapping("/api/combo")
public class ComboController extends AbstractController<ComboEntity, Integer>{
    
    private final ComboService comboService;
    public ComboController(ComboService comboService) {
        super(comboService);
        this.comboService=comboService;
    }
    
    
    @PutMapping("/{id}")
    public ResponseEntity<ComboResponse> update(@PathVariable Integer id,@RequestBody ComboRequest request) {

        ComboEntity combo =comboService.update(id, request);

        if (combo == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                comboService.toResponse(combo)
        );
    }



    @PostMapping("/create")
    public ResponseEntity<ComboResponse> create(@RequestBody ComboRequest request) {

    ComboEntity combo =comboService.create(request);

    return ResponseEntity.status(HttpStatus.CREATED).body(comboService.toResponse(combo));
}
    
    
        @GetMapping("/search")
    public List<ComboResponse> findAll() {

        return comboService.listAll().stream()
                .map(comboService::toResponse).toList();
    }

       /*
        @GetMapping("/search")
        public List<StockAlertResponse> findAll() {

            return alertService.listAll()
                    .stream()
                    .map(alertService::toResponse)
                    .toList();
        }
        */

    @GetMapping("/details/{id}")
    public ResponseEntity<ComboResponse> findDetails(
            @PathVariable Integer id) {

        ComboEntity combo = comboService.searchById(id);

        if (combo == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(comboService.toResponse(combo));
    }            

   
}
