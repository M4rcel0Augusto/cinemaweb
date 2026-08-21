/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.MovieEntity;
import com.pi.cinemaweb.data.MovieRepository;
import org.springframework.stereotype.Service;

/**
 *
 * @author conve
 */

@Service
public class MovieService extends AbstractService<MovieEntity, Integer>{
    
    public MovieService(MovieRepository repository){
        super(repository);
    }
    
    
    
    
    public MovieEntity update(Integer movieId, MovieEntity movieRequest){
        
        MovieEntity movie = searchById(movieId);
        
        if(movie!=null){
            movie.setName(movieRequest.getName());
            movie.setDuration(movieRequest.getDuration());
            movie.setGenre(movieRequest.getGenre());
            
            return repository.save(movie);
        }
        return null;
        
        
    
    }
}
