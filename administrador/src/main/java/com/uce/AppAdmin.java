package com.uce;

import com.uce.controllers.services.EditarReservasService;
import com.uce.controllers.services.VisualizarReservasService;
import com.uce.services.MakeReservationService;
import java.time.LocalDateTime;
import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;

public class AppAdmin {

    public static void main(String[] args) {

        try(SeContainer container = SeContainerInitializer.newInstance().initialize()){

            MakeReservationService reserva = container.select(MakeReservationService.class).get();
            VisualizarReservasService visualizarService = container.select(VisualizarReservasService.class).get();
            EditarReservasService editarService = container.select(EditarReservasService.class).get();
/* 
            String reservaId = reserva.makeReservation(
                    "Santiago",
                    "Villarreal",
                    "santiagovillarreal2323@gmail.com",
                    LocalDateTime.of(2026, 11, 15, 22, 0),
                    6
            );
*/
            //System.out.println("Reserva creada con ID: " + reservaId);

           //editarService.editarNumeroComensales("3829af45-7cee-427c-8843-02f95c577900", 28);
           //editarService.cancelarReserva("3829af45-7cee-427c-8843-02f95c577900");
           visualizarService.listarReservas();
        }
    }
    
}
