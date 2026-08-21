/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.pi.cinemaweb.data;

/**
 *
 * @author conve
 */

import jakarta.persistence.Entity; 
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 
import jakarta.persistence.Id; 
import jakarta.persistence.Table; 
import lombok.Data;
import jakarta.validation.constraints.NotNull;
@Data
@Entity
@Table(name="movie")
public class MovieEntity {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    @NotNull(message="Nome obrigatório")
    private String name;
    @NotNull(message="Duração obrigatória")
    private Short  duration; //em minutos
    @NotNull(message="Gênero obrigatório")
    private String genre;
    /*
    id int not null auto_increment,
movie_name varchar(100) not null,
duration_minutes int not null,
genre varchar(50) not null,
    */
}

//spring.jpa.hibernate.ddl-auto=create-drop
//spring.jpa.hibernate.ddl-auto=update