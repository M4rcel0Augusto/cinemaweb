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
@RequestMapping("/combo")
public class ComboViewController {

    @GetMapping
    public String combo() {
        return "combo";
    }

    @GetMapping("/create")
    public String create() {
        return "combo-create";
    }

   
    
    @GetMapping("/view/{id}")
    public String view(@PathVariable Integer id) {
        return "combo-view";
    }
}
