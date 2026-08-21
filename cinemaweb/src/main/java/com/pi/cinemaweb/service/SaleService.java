/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.ComboEntity;
import com.pi.cinemaweb.data.ComboRepository;
import com.pi.cinemaweb.data.ItemComboEntity;
import com.pi.cinemaweb.data.ItemSaleEntity;
import com.pi.cinemaweb.data.ProductEntity;
import com.pi.cinemaweb.data.ProductRepository;
import com.pi.cinemaweb.data.SaleEntity;
import com.pi.cinemaweb.data.SaleRepository;
import com.pi.cinemaweb.data.ScreeningEntity;
import com.pi.cinemaweb.data.ScreeningRepository;
import com.pi.cinemaweb.dto.request.ItemSaleRequest;
import com.pi.cinemaweb.dto.request.SaleRequest;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

/**
 *
 * @author conve
 */
@Service
public class SaleService extends AbstractService<SaleEntity, Integer> {
    
    
    private final ProductRepository productRepository;
    private final ComboRepository comboRepository;
    private final StockAlertService stockAlertService;
    private final ScreeningRepository screeningRepository;
    
    
    public SaleService(SaleRepository repository,
            ProductRepository productRepository,
            ComboRepository comboRepository,
            StockAlertService stockAlertService,
            ScreeningRepository screeningRepository) {
        super(repository);
        
        this.productRepository=productRepository;
        this.comboRepository=comboRepository;
        this.stockAlertService=stockAlertService;
        this.screeningRepository=screeningRepository;
    }
    
    
    // Se ocorrer um erro durante a persistência, o @Transactional faz com que as coisas voltem ao seu estado original.
    @Transactional
    public SaleEntity create(SaleRequest request) {
        
        ScreeningEntity screening =findScreening(request.getScreeningId());

        SaleEntity sale = new SaleEntity();

        sale.setScreening(screening);
        sale.setSaleDateTime(LocalDateTime.now());

    

        createSaleItems(sale, request);

        setPrices(sale);

        sale.setTotal(calculateTotal(sale));
        
        Map<Integer, Integer> requiredStock= calculateRequiredStock(sale);

        validateStock(requiredStock);

        updateStock(requiredStock);
        //StockAlert
        checkStockAlerts(requiredStock);

        return repository.save(sale);
    }
    

    
    //searchById, só que com exception.
    //É possível otimizar a pesquisa usando HashMap.
    private ProductEntity findProduct(Integer productId) {

    return productRepository.findById(productId)
            .orElseThrow(() ->
                    new IllegalArgumentException(
                            "Produto não encontrado: " + productId
                    )
            );
}   
    private ComboEntity findCombo(Integer comboId) {

    return comboRepository.findById(comboId)
            .orElseThrow(() ->
                    new IllegalArgumentException(
                            "Combo não encontrado: " + comboId
                    )
            );
}
    
    private void createSaleItems(SaleEntity sale, SaleRequest request){
    
        for(ItemSaleRequest itemRequest: request.getItems()){
            
            if(itemRequest.getProductId()!=null){
            
                ProductEntity product=findProduct(itemRequest.getProductId());
                sale.addProduct(product, itemRequest.getQuantity());
                
            
            }else if(itemRequest.getComboId()!=null){
            
                ComboEntity combo = findCombo(itemRequest.getComboId());
                sale.addCombo(combo, itemRequest.getQuantity());
            
            }else{
            
                 throw new IllegalArgumentException(
                    "Item da venda deve possuir produto ou combo.");
                
            }
        
        }
    
    }
    
    private void setPrices(SaleEntity sale) {

        for (ItemSaleEntity item : sale.getItems()) {

            if (item.getProduct() != null) {

                ProductEntity product = item.getProduct();

                item.setUnitPrice(product.getUnitPrice());
                item.setUnitCost(product.getUnitCost());

            }else if (item.getCombo() != null) {

                ComboEntity combo = item.getCombo();

                item.setUnitPrice(combo.getPrice());
                item.setUnitCost(combo.calculateCost());
            }
        }
}
    private BigDecimal calculateTotal(SaleEntity sale) {

        BigDecimal total = BigDecimal.ZERO;

        for (ItemSaleEntity item : sale.getItems()) {

            BigDecimal itemTotal = item.getUnitPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            total = total.add(itemTotal);
        }

        return total;
}
    
    
    /**Para calcular quantos produtos do estoque 
     * serão gastos ao realizar a venda de
     * produtos deretos ou combos.
    */
    private Map<Integer, Integer> calculateRequiredStock(SaleEntity sale){
    
        Map<Integer, Integer> requiredStock = new HashMap<>();
        
        for(ItemSaleEntity item: sale.getItems()){
        
            //venda direta
            if(item.getProduct()!=null){
            
                Integer productId= item.getProduct().getId();
                Integer quantity = item.getQuantity();
                
                requiredStock.merge(productId, quantity, Integer::sum);
                
                //venda em combo
            }else if(item.getCombo()!=null){
                
                ComboEntity combo= item.getCombo();
                
                for(ItemComboEntity comboItem: combo.getItems()){
                
                    Integer productId = comboItem.getProduct().getId();
                    Integer quantity= comboItem.getQuantity()*item.getQuantity();
                    
                    requiredStock.merge(productId, quantity, Integer::sum);
                    
                }
            
            }
        
        }
        
        return requiredStock;
    
    }
    
    
    //Verifica se a quantidade pedida não é maior que o estoque
    private void validateStock(Map<Integer, Integer> requiredStock){
            
        /*Map<Integer, Integer> requiredStock = calculateRequiredStock(sale);*/
        
        for(Map.Entry<Integer, Integer> entry : requiredStock.entrySet()){
        
            Integer productId = entry.getKey();
            Integer requiredQuantity = entry.getValue();
            if(requiredQuantity<=0){
                throw new IllegalArgumentException(
                "A quantidade deve ser maior que zero."
        );
            }
            
            ProductEntity product = findProduct(productId);
            //o pedido não pode ser maior que o estoque
            if(product.getQuantityInstock()< requiredQuantity){
            
                throw new IllegalArgumentException(
                    "Estoque insuficiente para o produto: "
                    + product.getProductName());
            
            }
            
        }
        
    }
    
    private void updateStock(Map<Integer, Integer> requiredStock){
    
       /* Map<Integer, Integer> requiredStock = calculateRequiredStock(sale);*/
        
        for (Map.Entry<Integer, Integer> entry : requiredStock.entrySet()) {
    
            Integer productId = entry.getKey();
            Integer quantity = entry.getValue();
            
            ProductEntity product = findProduct(productId);
            
            product.setQuantityInstock(product.getQuantityInstock()-quantity);
    
            /*productRepository.save(product);*/
    }
    }
    
    private void checkStockAlerts(Map<Integer, Integer> requiredStock){
    
        for(Integer productId: requiredStock.keySet()){
        
            stockAlertService.checkProduct(productId);
        
        }
    
    }
    
    
    private ScreeningEntity findScreening(Integer screeningId) {

    if (screeningId == null) {
        throw new IllegalArgumentException(
            "A sessão é obrigatória."
        );
    }

    ScreeningEntity screening =
            screeningRepository.findById(screeningId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Sessão não encontrada: " + screeningId
                    )
                );

    if (screening.getEnd().isBefore(LocalDateTime.now())) {
        throw new IllegalArgumentException(
            "Não é possível realizar uma venda para uma sessão encerrada."
        );
    }

    return screening;
}
    
    
}
