/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.dto.response;

/**
 *
 * @author conve
 */
import com.pi.cinemaweb.data.ProductType;
import com.pi.cinemaweb.data.Size;
import lombok.Data;

@Data
public class ItemComboResponse {

    private Integer productId;
    private String productName;
    private ProductType productType;
    private Size size;
    private Integer quantity;
    private java.math.BigDecimal unitCost;
}