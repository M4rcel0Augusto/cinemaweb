/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.ItemSaleEntity;

/**
 *
 * Classe criada para realizar testes com o método refund(),
 * de item sale, sem persistir nenhum dado.
 * Afora esta classe, StockAlertRule também foi criado para
 * para realizar testes unitários
 */
public class ItemSaleRule {
    
     public void refund(ItemSaleEntity item, Integer refundQuantity) {

    

        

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

        
}
}
