package com.uce;

import com.uce.controllers.services.DisponibilidadMesasService;
import com.uce.services.MakeReservationService;

import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;

public class AppCliente {

    public static void main(String[] args) {

        try(SeContainer container = SeContainerInitializer.newInstance().initialize()) {

            MakeReservationService reserva = container.select(MakeReservationService.class).get();
            DisponibilidadMesasService disponibilidadService = container.select(DisponibilidadMesasService.class).get();
/* 
            String reservaId = reserva.makeReservation(
                    "Santiago",
                    "Villarreal",
                    "santiagovillarreal2323@gmail.com",
                    LocalDateTime.of(2026,2,28,11,0),
                    50
            );

            System.out.println("Reserva creada con ID: " + reservaId);

            disponibilidadService.consultarMesasDisponibles(LocalDateTime.of(2026,12,25,19,0));
*/
            
        }
    }
}
