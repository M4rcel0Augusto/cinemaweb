/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.dto.request;

import java.math.BigDecimal;
import java.util.List;
import lombok.Data;

/**
 *
 * @author conve
 */

@Data
public class ComboRequest {
    
    private String name;
    
    private BigDecimal price;
    
    private List<ItemComboRequest> items;
    
}
