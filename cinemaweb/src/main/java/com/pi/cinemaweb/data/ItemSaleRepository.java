/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pi.cinemaweb.data;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author conve
 */
@Repository
public interface ItemSaleRepository extends JpaRepository<ItemSaleEntity, Integer>{
    //dos pedidos mais novos, para os mais velhos.
    //Isso facilitará o reembolso
    List<ItemSaleEntity> findAllByOrderByIdDesc();
    
}
