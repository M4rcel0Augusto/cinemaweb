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
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

@Data
public class ComboResponse {

    private Integer id;
    private String name;
    private BigDecimal price;
    private BigDecimal cost;

    private List<ItemComboResponse> items = new ArrayList<>();
}