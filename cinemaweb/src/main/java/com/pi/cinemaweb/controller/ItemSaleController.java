/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;

import com.pi.cinemaweb.data.ItemSaleEntity;
import com.pi.cinemaweb.dto.request.RefundRequest;
import com.pi.cinemaweb.dto.response.ItemSaleHistoryResponse;
import com.pi.cinemaweb.service.ItemSaleService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author conve
 */
@RestController
@RequestMapping("/api/history")
public class ItemSaleController extends AbstractController<ItemSaleEntity, Integer>{
    
    private final ItemSaleService itemSaleService;
    
    public ItemSaleController(ItemSaleService itemSaleService) {
        super(itemSaleService);
        this.itemSaleService=itemSaleService;
    }
    @GetMapping("/list")
    public ResponseEntity<List<ItemSaleHistoryResponse>> listHistory() {

        return ResponseEntity.ok(
            itemSaleService.listHistory()
        );
    }

    @PutMapping("/{id}/refund")
    public ResponseEntity<ItemSaleEntity> refund(
        @PathVariable Integer id,
        @RequestBody RefundRequest request) {

    ItemSaleEntity item =
            itemSaleService.refund(id, request.getQuantity());

    if (item == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(item);
}
    
}
