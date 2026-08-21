/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;

import com.pi.cinemaweb.service.AbstractService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 *
 * @author conve
 */
public class AbstractController<T,ID> {
                                            
    protected final AbstractService<T, ID> service;

    public AbstractController(AbstractService<T, ID> service) {
        this.service = service;
    }
    
    @GetMapping
    public ResponseEntity<List<T>> list(){
        
        return ResponseEntity.ok(service.listAll());
    
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<T> buscar(@PathVariable ID id){
        
        T entity =service.searchById(id);
        if(entity==null){
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(entity);
    }
    
    @PostMapping
    public ResponseEntity<T> save(@RequestBody T entity){
        
        return ResponseEntity.ok(service.save(entity));
    
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable ID id){
    
        service.delete(id);
        return ResponseEntity.ok().build();
    }
    
    
    
}
