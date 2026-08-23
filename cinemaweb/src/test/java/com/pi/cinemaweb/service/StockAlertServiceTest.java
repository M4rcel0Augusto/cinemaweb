/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.ProductEntity;
import com.pi.cinemaweb.data.StockAlertEntity;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author conve
 */
public class StockAlertServiceTest {
    
    public StockAlertServiceTest() {
    }
    
    
    
     @Test
    public void stockBelowMinimumID8() {
        //Rule está sendo usado unicamente para realizar os
        //testes unitários com o método isBelowMinimum()
        StockAlertRule rule = new StockAlertRule();

        boolean result =
                rule.isBelowMinimum(5, 10);

        assertTrue(result);
    }
    
    @Test
    public void stockEqualsMinimumID9() {

        StockAlertRule rule = new StockAlertRule();

        boolean result =
                rule.isBelowMinimum(10, 10);

        assertFalse(result);
    }
    
    @Test
    public void stockOverMinimumID10() {

        StockAlertRule rule = new StockAlertRule();

        boolean result =
                rule.isBelowMinimum(15, 10);

        assertFalse(result);
    }
}


