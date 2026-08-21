/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.dto.request;

import lombok.Data;

/**
 *
 * @author conve
 */
@Data
public class ItemSaleRequest {
    
    private Integer productId;
    
    private Integer comboId;
    
    private Integer quantity;
}
