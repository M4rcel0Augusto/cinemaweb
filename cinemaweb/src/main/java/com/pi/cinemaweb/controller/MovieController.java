/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.controller;

import com.pi.cinemaweb.data.MovieEntity;
import com.pi.cinemaweb.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author conve
 */
@RestController
@RequestMapping("/api/movie")// /api/ para evitar conflito com o WebController
public class MovieController extends AbstractController<MovieEntity, Integer>{
    
    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        super(movieService);
        this.movieService = movieService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieEntity> update(
            @PathVariable Integer id,
            @RequestBody MovieEntity movie) {

        MovieEntity movieUp = movieService.update(id, movie);

        if (movieUp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(movieUp);
    }
    
}


