package com.uce.services;

import java.time.LocalDateTime;

import jakarta.inject.Inject;
import com.uce.usercases.MakeReservationUserCase;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class MakeReservationService{ 
    
    @Inject
    private MakeReservationUserCase userCase; 
    
    public String makeReservation(String nombre, String apellido, String email, LocalDateTime fechaReserva, int numeroComensales) { 
        return userCase.makeReservation(nombre, apellido, email, fechaReserva, numeroComensales); 
        
    } 
}
