/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.ComboEntity;
import com.pi.cinemaweb.data.ItemSaleEntity;
import com.pi.cinemaweb.data.ItemSaleRepository;
import com.pi.cinemaweb.dto.response.DataResponse;
import com.pi.cinemaweb.dto.response.DataSummaryResponse;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class DataService {

    private final ItemSaleRepository itemSaleRepository;

    public DataService(ItemSaleRepository itemSaleRepository) {
        this.itemSaleRepository = itemSaleRepository;
    }

    public DataSummaryResponse getData() {

        List<ItemSaleEntity> items =itemSaleRepository.findAll();

        Map<String, DataResponse> monthlyData =calculateMonthlyData(items);

        return createSummary(monthlyData);
    }
    
    private Map<String, DataResponse> calculateMonthlyData(List<ItemSaleEntity> items) {

    Map<String, DataResponse> monthlyData =new LinkedHashMap<>();

    for (ItemSaleEntity item : items) {

        if (item.getSale() == null ||
            item.getSale().getSaleDateTime() == null) {
            continue;
        }

        String month =item.getSale().getSaleDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        DataResponse data = monthlyData.computeIfAbsent(month,this::createMonth);
        BigDecimal revenue = calculateRevenue(item);
        BigDecimal cost = calculateCost(item);
        BigDecimal profit = revenue.subtract(cost);
        data.setRevenue(data.getRevenue().add(revenue));
        data.setCost(data.getCost().add(cost));
        data.setProfit(data.getProfit().add(profit));
    }

    return monthlyData;
}
    
    private DataSummaryResponse createSummary(Map<String, DataResponse> monthlyData){

    BigDecimal totalRevenue =BigDecimal.ZERO;
    BigDecimal totalCost =BigDecimal.ZERO;
    BigDecimal totalProfit =BigDecimal.ZERO;

    for (DataResponse data : monthlyData.values()) {

        totalRevenue =totalRevenue.add(data.getRevenue());
        totalCost =totalCost.add(data.getCost());
        totalProfit =totalProfit.add(data.getProfit());}

    DataSummaryResponse response = new DataSummaryResponse();

    response.setMonths(new ArrayList<>(monthlyData.values()));

    response.setTotalRevenue(totalRevenue);
    response.setTotalCost(totalCost);
    response.setTotalProfit(totalProfit);

    return response;
}


    private DataResponse createMonth(String month) {

        DataResponse response = new DataResponse();

        response.setMonth(month);
        response.setRevenue(BigDecimal.ZERO);
        response.setCost(BigDecimal.ZERO);
        response.setProfit(BigDecimal.ZERO);

        return response;
    }


    private BigDecimal calculateRevenue(ItemSaleEntity item){

        int soldQuantity =item.getQuantity() - item.getRefundQuantity();

        if (soldQuantity <= 0) {
            return BigDecimal.ZERO;
        }

        return item.getUnitPrice().multiply(BigDecimal.valueOf(soldQuantity));
    }


    private BigDecimal calculateCost(ItemSaleEntity item){
        
        int quantity =item.getQuantity();

        if (quantity <= 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal unitCost;
        if (item.getCombo() != null) {

            ComboEntity combo =item.getCombo();
            unitCost =combo.calculateCost();

        } else {

            unitCost =item.getUnitCost();}
            return unitCost.multiply( BigDecimal.valueOf(quantity));
    }
}
