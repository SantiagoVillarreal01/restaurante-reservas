package com.uce.controllers.services;

import com.uce.logic.usercases.EditarReservasUserCase;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.LocalDateTime;

@ApplicationScoped
public class EditarReservasService {

    @Inject
    private EditarReservasUserCase userCase;

    public void editarFechaReserva(String reservaId, LocalDateTime nuevaFecha) {
        userCase.editarFechaReserva(reservaId, nuevaFecha);
    }

    public void editarNumeroComensales(String reservaId, int nuevoNumeroComensales) {
        userCase.editarNumeroComensalesReserva(reservaId, nuevoNumeroComensales);
    }

    public void cancelarReserva(String reservaId) {
        userCase.cancelarReserva(reservaId);
    }
    
}
