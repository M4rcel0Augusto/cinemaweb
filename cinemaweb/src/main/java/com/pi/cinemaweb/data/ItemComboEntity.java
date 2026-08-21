/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.data;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 *
 * @author conve
 */
@Data
@Entity
@Table(
    name = "item_combo",uniqueConstraints = {
        @UniqueConstraint(columnNames = {"combo_id", "product_id"})
    }
)
public class ItemComboEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "combo_id", nullable = false)
    @JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private ComboEntity combo;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    @JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private ProductEntity product;

    @Column(nullable = false)
    private Integer quantity;

    
    
    
    /*
    create table combo_item(
combo_id INT NOT NULL,
product_id INT NOT NULL,
quantity INT NOT NULL,

PRIMARY KEY (combo_id, product_id),

FOREIGN KEY (combo_id) REFERENCES combo(id),
FOREIGN KEY (product_id) REFERENCES product(id)

    */
}
