/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.Data;

/**
 *
 * @author conve
 */

@Data
@Entity
@Table(name="product")
public class ProductEntity {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "product_name", nullable = false)
    @NotNull(message="Nome obrigatório")
    private String productName;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "product_type", nullable = false) 
    @NotNull(message="Informe o Tipo")
    private ProductType productType;
    @Enumerated(EnumType.STRING)
    @Column(name = "size") 
    
    private Size size; //XL, L, M, S...
    @Column(name="quantity_in_stock")
    private Integer quantityInstock;
    @Column(name="unit_cost")
    private BigDecimal unitCost;
    @NotNull(message="Preço obrigatório")
    @Column(name="unit_price")
    private BigDecimal unitPrice;
  
    
    
    /*
    create table product(
id int not null auto_increment,
product_name varchar(256) not null,
product_type ENUM('FOOD', 'DRINK', 'TICKET', 'OTHER') NOT NULL,
size char(2), -- XL, L, M, S. Será usado um jCOmboBox.
				
quantity_in_stock int not null,                
unit_price decimal(10,2) not null,
unit_cost decimal(10,2) not null,
primary key(id)


);
    */
    
}
