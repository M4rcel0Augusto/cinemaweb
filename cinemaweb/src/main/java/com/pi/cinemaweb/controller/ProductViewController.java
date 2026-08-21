/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author conve
 */
@Controller
@RequestMapping("/product")
public class ProductViewController {

    @GetMapping
    public String listPage() {
        return "product"; // Abre o arquivo products.html
    }

    @GetMapping("/new")
    public String formPage() {
        return "product-form"; // Próxima tela de cadastro/edição
    }

    @GetMapping("/edit/{id}")
    public String editPage() {
        return "product-form";
    }
}
