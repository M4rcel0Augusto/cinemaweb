/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * Classe mãe com crud básico.
 */
public abstract class AbstractService<T, ID> {
    
    protected final JpaRepository<T,ID> repository;

    public AbstractService(JpaRepository<T, ID> repository) {
        this.repository = repository;
    }
    
    public List<T> listAll(){
        
        return repository.findAll();
    
    
    }
    
    public T searchById(ID id){
    
        return repository.findById(id).orElse(null);
    
    }
    
    public T save(T entity){
    
        return repository.save(entity);
    
    }
    
    public void delete(ID id){
    
        repository.deleteById(id);
    
    }
    
    
    
}
