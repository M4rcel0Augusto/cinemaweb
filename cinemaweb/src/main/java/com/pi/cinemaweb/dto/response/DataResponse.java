/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.dto.response;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class DataResponse {

    private String month;

    private BigDecimal revenue;

    private BigDecimal cost;

    private BigDecimal profit;
}
