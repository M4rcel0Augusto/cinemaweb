/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

/**
 *Classe criada para isolar o método
 * isBelowMinimum() do StockAlertService,
 * para realizar o teste unitário sem
 * correr o risco de persistir algum dado.
 * 
 */
public class StockAlertRule {
    
     public boolean isBelowMinimum(
            int quantityInStock,
            int minimumQuantity) {

        return quantityInStock < minimumQuantity;
    
}
}
