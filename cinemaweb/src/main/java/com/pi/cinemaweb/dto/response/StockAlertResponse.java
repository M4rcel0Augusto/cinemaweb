/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.dto.response;

import lombok.Data;

/**
 *
 * @author conve
 */
//para não ter que remover o @JsonIgnore do Alert
@Data
public class StockAlertResponse {

    private Integer id;
    private Integer productId;

    private int minimumQuantity;
    private boolean belowMinimum;
}