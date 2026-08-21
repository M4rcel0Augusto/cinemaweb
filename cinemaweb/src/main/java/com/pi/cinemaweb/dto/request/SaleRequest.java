/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.dto.request;

import java.util.List;
import lombok.Data;

/**
 *
 * @author conve
 */

@Data
public class SaleRequest {
    
    private Integer screeningId;
    //pega produto, combo, e quantidade
    private List<ItemSaleRequest> Items;
    
}
