/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.dto.response;

/**
 *
 * @author conve
 */
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class ItemSaleHistoryResponse {

    private Integer id;

    private Integer saleId;

    private LocalDateTime saleDateTime;

    private Integer productId;

    private String productName;

    private Integer comboId;

    private String comboName;

    private Integer quantity;

    private Integer refundQuantity;

    private BigDecimal unitPrice;

    private BigDecimal unitCost;
}
