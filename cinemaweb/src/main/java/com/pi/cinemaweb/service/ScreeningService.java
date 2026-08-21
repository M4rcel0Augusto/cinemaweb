/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pi.cinemaweb.service;

import com.pi.cinemaweb.data.MovieEntity;
import com.pi.cinemaweb.data.ScreeningEntity;
import com.pi.cinemaweb.data.ScreeningRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author conve
 */


@Service
public class ScreeningService extends AbstractService<ScreeningEntity, Integer>{
    
    private final MovieService movieService;
    private final ScreeningRepository screeningRepository;
    public ScreeningService(ScreeningRepository repository,
            MovieService movieService, ScreeningRepository screeningRepository){
        
        super(repository);
        this.movieService = movieService;
        this.screeningRepository=screeningRepository;
    
    }
    
    public List<ScreeningEntity> list(boolean filterUpcomingOnly) {
        if (filterUpcomingOnly) {
                                        //filtro on
            return screeningRepository.findByStartGreaterThanEqualOrderByStartAsc(LocalDateTime.now());
        }                               //filtro off
        return screeningRepository.findAllByOrderByStartAsc();
    }
 
    public ScreeningEntity create(ScreeningEntity screening){
        if (screening == null || screening.getMovie() == null || screening.getMovie().getId() == null) {
        throw new IllegalArgumentException("O filme é obrigatório para cadastrar uma sessão.");
    }
       
        MovieEntity movie = movieService.searchById(
            screening.getMovie().getId());
        
        if(movie==null){
            return null;
        
        }
        screening.setMovie(movie);
        calculateEnd(screening);
        
        return repository.save(screening);
    }
    
    
   
    
     private void calculateEnd(ScreeningEntity screening){
    
        MovieEntity movie=screening.getMovie();
        
        LocalDateTime end= screening.getStart().plusMinutes(movie.getDuration());
        
        screening.setEnd(end);
    }
     
     public List<ScreeningEntity> listAvailableForSale() {

        return screeningRepository.findByEndGreaterThanEqualOrderByStartAsc(LocalDateTime.now());
}
    
    /*
    public ScreeningEntity update(Integer id, ScreeningEntity request){
        
        ScreeningEntity screening = searchById(id);
        
        if(screening==null){
            return null;
        }
        
        MovieEntity movie= movieService.searchById(request.getMovie().getId());
        
        if(movie==null){
            return null;
        }
        screening.setMovie(movie);
        screening.setStart(request.getStart());
        
        calculateEnd(screening);
        
        return repository.save(screening);
    
    }
    */
    //|It calculates when the screening will end.
  
    
}
