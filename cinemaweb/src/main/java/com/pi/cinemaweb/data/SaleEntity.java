/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.data;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 *
 * @author conve
 */


//Funcionará como uma lista. Assim sendo, a mesma pessoa(id) poderá comprar mais de um item
@Data
@Entity
@Table(name="Sale")
public class SaleEntity {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    
    private LocalDateTime saleDateTime;
    @ManyToOne
    @JoinColumn(name = "screening_id")
    @JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private ScreeningEntity screening;
    @Column(nullable = false)
    private BigDecimal  total; //the price the client will be charged.
    
    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL)
    private List<ItemSaleEntity> items = new ArrayList<>();
    
    
    public void addItem(ItemSaleEntity item) {
    items.add(item);
    item.setSale(this);
}
    //Alterar método do ComboEntity para receber qauntidade
    public void addProduct(ProductEntity product, int quantity){
        if(quantity>0){
        for(ItemSaleEntity item: items){
    
            if(item.getProduct() != null && item.getProduct().getId().equals(product.getId())){
            
                item.setQuantity(item.getQuantity()+quantity);
                return;
            }
    }
        ItemSaleEntity newItem = new ItemSaleEntity();
        newItem.setProduct(product);
        newItem.setQuantity(quantity);
        
        addItem(newItem);//chama o método a cima
        }else{
        throw new IllegalArgumentException(
            "A quantidade deve ser maior que zero."
        );
    
    }
    }
    
    public void addCombo(ComboEntity combo, int quantity){
        
         if (quantity <= 0) {
        throw new IllegalArgumentException(
            "A quantidade deve ser maior que zero."
        );
    }
        for(ItemSaleEntity item: items){
            
            if(item.getCombo()!=null && item.getCombo().getId().equals(combo.getId())){
                
                item.setQuantity(item.getQuantity()+quantity);
                return;
            }
        }
        ItemSaleEntity item =new ItemSaleEntity();
        
        item.setCombo(combo);
        item.setQuantity(quantity);
        
        addItem(item);
    }
    
    
    
    
}

/*
        create table sale( -- como uma lista. É útil para identificar quando foram feitos pedidos maiores de uma unidade.
id BIGINT not null auto_increment primary key,
sale_datetime datetime not null,

screening_id INT NOT NULL,
total_amount DECIMAL(10,2) NOT NULL,


CONSTRAINT fk_sale_screening
FOREIGN KEY (screening_id) REFERENCES screening (id)


);

    */
