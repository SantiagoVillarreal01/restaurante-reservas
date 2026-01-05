package com.uce.controllers.services;

import java.util.List;

import com.uce.logic.usercases.VisualizarReservasUserCase;
import com.uce.persistence.entities.ReservaEntity;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class VisualizarReservasService {

    @Inject
    private VisualizarReservasUserCase userCase;

    public void listarReservas() {
        List<ReservaEntity> lista = userCase.obtenerReservas();
        if (lista.isEmpty()) {
            System.out.println("La base de datos está VACÍA.");
        } else {
            System.out.println("Se encontraron " + lista.size() + " reservas:");
            lista.forEach(r -> {
                System.out.println("ID: " + r.getReservaId() + 
                                " | Fecha: " + r.getFechaHoraReserva() + 
                                " | Cliente: " + r.getUsuario().getNombre() +
                                " | Numero de Comensales: " + r.getNumeroComensales() +
                                " | Numero de mesas: " + r.getMesasReservadas() +
                                " | Estado: " + r.getEstadoReserva());
            });
        }
    }
    
}
