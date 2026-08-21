/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.data;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

@Data
@Entity
@Table(name="combo")
public class ComboEntity {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    @NotNull(message="Nomeie o combo")
    private String name;
    @NotNull(message="Informe o preço")
    private BigDecimal price;
    @OneToMany(
    mappedBy ="combo",
    cascade = CascadeType.ALL,
    orphanRemoval = true
    )
    private List<ItemComboEntity> items = new ArrayList<>();
    
    
    //Será chamado em addProduct
    public void addItem(ItemComboEntity item) {
    items.add(item);
    item.setCombo(this);
}
    
    /**
    * Se o produto ainda não estiver relacionado com o id do combo,
    * ele será adicionado.
    * Se ele já existir, a quantidade será aumentada.
    * Essa lógica também será aplicada em Sale.
    */
    public void addProduct(ProductEntity product, int quantity){
        if(quantity>0){
        for(ItemComboEntity item: items){
            
            if(item.getProduct().getId().equals(product.getId())){
                item.setQuantity(item.getQuantity() +quantity);
                return;
            
            }
        
        }
        
        ItemComboEntity newItem= new ItemComboEntity();
        newItem.setProduct(product);
        newItem.setQuantity(quantity);
        
        addItem(newItem);
        }else{
        throw new IllegalArgumentException(
            "A quantidade deve ser maior que zero."
        );
        }
        
    
    }
    
    
    public BigDecimal calculateCost(){
    
        BigDecimal cost =BigDecimal.ZERO;
        
        for(ItemComboEntity item: items){
            
            BigDecimal productCost = item.getProduct().getUnitCost();
            BigDecimal itemCost= productCost.multiply(BigDecimal.valueOf(item.getQuantity()));
            
            cost=cost.add(itemCost);
        }
        return cost;
    }
   
}
