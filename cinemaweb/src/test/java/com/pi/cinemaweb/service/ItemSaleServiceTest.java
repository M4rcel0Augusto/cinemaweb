/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.ComboEntity;
import com.pi.cinemaweb.data.ItemSaleEntity;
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
public class ItemSaleServiceTest {
    
    public ItemSaleServiceTest() {
    }
    
    private final ItemSaleRule rule = new ItemSaleRule();
    
    @Test
    public void mustRefundID4(){
    
        ItemSaleEntity item = new ItemSaleEntity();
        
        item.setQuantity(2);
        item.setRefundQuantity(0);
        
        assertDoesNotThrow(()-> rule.refund(item, 1));
    }
    @Test
    public void mustNotRefundID5(){
    
        ItemSaleEntity item = new ItemSaleEntity();
        
        item.setQuantity(5);
        item.setRefundQuantity(0);
        
        assertThrows(IllegalArgumentException.class,()-> rule.refund(item, 10));
    }
    @Test
     public void mustNotAllowZeroQuantityID6(){
    
        ItemSaleEntity item = new ItemSaleEntity();
        
        item.setQuantity(0);
        item.setRefundQuantity(0);
        
        assertThrows(IllegalArgumentException.class,()-> rule.refund(item, 0));
    }
     @Test
     public void mustNotAllowComboRefundID7(){
    
        ItemSaleEntity item = new ItemSaleEntity();
        ComboEntity combo = new ComboEntity();
        
        item.setCombo(combo);
        item.setQuantity(2);
        item.setRefundQuantity(0);
        
        assertThrows(IllegalArgumentException.class,()-> rule.refund(item, 1));
    }
     
     
    
    
    
    
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}

