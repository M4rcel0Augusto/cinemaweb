/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.ItemSaleEntity;
import com.pi.cinemaweb.data.ItemSaleRepository;
import com.pi.cinemaweb.dto.response.ItemSaleHistoryResponse;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author conve
 */
@Service
public class ItemSaleService extends AbstractService<ItemSaleEntity, Integer>{
    
    private final ItemSaleRepository repository;
    
    public ItemSaleService(ItemSaleRepository repository) {
        super(repository);
        this.repository =repository;
    }
    
    public ItemSaleEntity refund(Integer itemSaleId, Integer refundQuantity) {

    ItemSaleEntity item = searchById(itemSaleId);

    if (item == null) {
        return null;
    }
    
    if (item.getCombo() != null) {
        throw new IllegalArgumentException(
            "Combos não podem ser reembolsados."
        );
    }
    
    if (refundQuantity <= 0) {
        throw new IllegalArgumentException(
            "A quantidade para reembolso deve ser maior que zero."
        );
    }

    int totalRefunded = item.getRefundQuantity() + refundQuantity;

    if (totalRefunded > item.getQuantity()) {
        throw new IllegalArgumentException(
            "A quantidade reembolsada não pode ser maior que a quantidade vendida.");
    }

    item.setRefundQuantity(totalRefunded);

    return repository.save(item);
}
    
    public List<ItemSaleHistoryResponse> listHistory() {

    List<ItemSaleEntity> items = repository.findAllByOrderByIdDesc();

    return items.stream()
            .map(this::toHistoryResponse)
            .toList();
}


    private ItemSaleHistoryResponse toHistoryResponse(ItemSaleEntity item) {

        ItemSaleHistoryResponse response = new ItemSaleHistoryResponse();


        response.setId(item.getId());
        
        if (item.getSale() != null) {

            response.setSaleId(
                    item.getSale().getId()
            );

            response.setSaleDateTime(item.getSale().getSaleDateTime());
        }
        
        response.setQuantity(item.getQuantity());
        response.setRefundQuantity(item.getRefundQuantity());
        response.setUnitPrice(item.getUnitPrice());
        response.setUnitCost(item.getUnitCost());


        if (item.getProduct() != null) {

            response.setProductId(item.getProduct().getId());
            response.setProductName(item.getProduct().getProductName());
        }


        if (item.getCombo() != null) {

            response.setComboId(item.getCombo().getId() );
            response.setComboName(item.getCombo().getName());
        }


        return response;
    }
    
    
}
