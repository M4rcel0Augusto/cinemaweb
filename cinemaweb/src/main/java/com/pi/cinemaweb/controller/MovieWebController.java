/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/movie")
public class MovieWebController {

    
    @GetMapping
    public String index() {
        return "movie"; 
    }

    
    @GetMapping("/new")
    public String newMovie() {
        return "movie-form"; 
    }

    
    @GetMapping("/edit/{id}")
    public String editMovie(@PathVariable Integer id) {
        return "movie-form"; // Reaproveita a mesma tela de formulário para edição
    }
}
