/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.dto.response;

import java.math.BigDecimal;
import java.util.List;
import lombok.Data;

@Data
public class DataSummaryResponse {

    private List<DataResponse> months;

    private BigDecimal totalRevenue;

    private BigDecimal totalCost;

    private BigDecimal totalProfit;
}
