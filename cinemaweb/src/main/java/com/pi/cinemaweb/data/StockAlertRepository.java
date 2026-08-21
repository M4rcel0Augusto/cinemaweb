/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pi.cinemaweb.data;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author conve
 */
@Repository
public interface StockAlertRepository extends JpaRepository<StockAlertEntity, Integer>{
    /*
    Optional<T> is a container object introduced in Java 8 to represent a value that may or may not be present.
    A criação do alerta é opcional
    */
    Optional<StockAlertEntity> findByProductId(Integer productId);}
