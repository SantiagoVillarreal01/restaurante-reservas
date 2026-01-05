package com.uce.controllers.services;

import java.time.LocalDateTime;

import com.uce.logic.usercases.DisponibilidadMesasUserCase;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DisponibilidadMesasService {

    @Inject
    private DisponibilidadMesasUserCase userCase;

    public void consultarMesasDisponibles(LocalDateTime fechaHora) {
        System.out.println("Mesas disponibles: " + userCase.consultarMesasDisponibles(fechaHora));
    }
    
}
