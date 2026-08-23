/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.pi.cinemaweb.Entity;

import com.pi.cinemaweb.data.ComboEntity;
import com.pi.cinemaweb.data.ItemComboEntity;
import com.pi.cinemaweb.data.ProductEntity;
import java.math.BigDecimal;
import java.util.List;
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
public class ComboEntityTest {
    
    public ComboEntityTest() {
    }
    
     @Test //passou
    public void calculateCostTestID1() {

        
        ProductEntity product1 = new ProductEntity();
        product1.setUnitCost(new BigDecimal("2.00"));

        

       
        ItemComboEntity item1 = new ItemComboEntity();
        item1.setProduct(product1);
        item1.setQuantity(2);

    
       

    
        ComboEntity combo = new ComboEntity();
        combo.setItems(List.of(item1));

       //método em teste
        BigDecimal result = combo.calculateCost();

  
        BigDecimal expected = new BigDecimal("4.00");

        assertEquals(expected, result);
    }
    
    @Test //passou
    public void calculateCostTestID2() {

        
        ProductEntity productA = new ProductEntity();
        productA.setUnitCost(new BigDecimal("4.00"));

     
        ProductEntity productB = new ProductEntity();
        productB.setUnitCost(new BigDecimal("3.00"));

   
        ItemComboEntity itemA = new ItemComboEntity();
        itemA.setProduct(productA);
        itemA.setQuantity(1);

      
        ItemComboEntity itemB = new ItemComboEntity();
        itemB.setProduct(productB);
        itemB.setQuantity(1);

        
        ComboEntity combo = new ComboEntity();
        combo.setItems(List.of(itemA, itemB));

      
        BigDecimal result = combo.calculateCost();

       
        BigDecimal expected = new BigDecimal("7.00");

        assertEquals(expected, result);

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
    
    
}
    
    @Test //passou
    public void calculateCostTestID3(){

        
        ProductEntity productC = new ProductEntity();
        productC.setUnitCost(new BigDecimal("4.00"));

     
        ProductEntity productD = new ProductEntity();
        productD.setUnitCost(new BigDecimal("3.00"));

   
        ItemComboEntity itemC = new ItemComboEntity();
        itemC.setProduct(productC);
        itemC.setQuantity(2);

      
        ItemComboEntity itemD = new ItemComboEntity();
        itemD.setProduct(productD);
        itemD.setQuantity(4);

        
        ComboEntity combo = new ComboEntity();
        combo.setItems(List.of(itemC, itemD));

      
        BigDecimal result = combo.calculateCost();

       
        BigDecimal expected = new BigDecimal("20.00");

        assertEquals(expected, result);
}
}
