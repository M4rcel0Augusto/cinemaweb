/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pi.cinemaweb.data;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author conve
 */
@Repository
public interface ScreeningRepository extends JpaRepository<ScreeningEntity, Integer>{
     //Busca todas as sessões   
    List<ScreeningEntity> findAllByOrderByStartAsc();
    
    //Busca apenas as sessões que ainda não aconteceram
    List<ScreeningEntity> findByStartGreaterThanEqualOrderByStartAsc(LocalDateTime now);
    //para sale
    List<ScreeningEntity> findByEndGreaterThanEqualOrderByStartAsc(LocalDateTime now);
   
    
}
