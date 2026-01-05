package com.uce.logic.usercases;

import java.time.LocalDateTime;
import com.uce.persistence.entities.ReservaEntity;
import com.uce.persistence.query.ReservaQueryService;
import com.uce.transaction.ReservaTransaction;
import com.uce.impl.RestaurantPolicy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EditarReservasUserCase {

    @Inject
    private ReservaQueryService reservaQuery;

    @Inject
    private ReservaTransaction transactionService;

    @Inject
    private RestaurantPolicy restaurantPolicy;

    public void editarFechaReserva( String reservaId, LocalDateTime nuevaFechaHora) {

        ReservaEntity reserva = reservaQuery.buscarPorId(reservaId);

        if (reserva == null) {
            throw new IllegalArgumentException("Reserva no encontrada");
        }

        long personasReservadas = reservaQuery.contarComensales(nuevaFechaHora);

        if (personasReservadas + reserva.getNumeroComensales() > restaurantPolicy.capacidadMaxima()) {
            throw new IllegalStateException("No hay capacidad de personas en el nuevo horario");
        }

        long mesasReservadas = reservaQuery.obtenerMesasOcupadas(nuevaFechaHora);

        if (mesasReservadas + reserva.getMesasReservadas() > restaurantPolicy.numeroMesas()) {
            throw new IllegalStateException("No hay mesas disponibles en el nuevo horario");
        }

        reserva.setFechaHoraReserva(nuevaFechaHora);

        transactionService.editarReserva(reserva);
    }


    public void editarNumeroComensalesReserva(String reservaId, int nuevosComensales) {

        ReservaEntity reserva = reservaQuery.buscarPorId(reservaId);

        if (reserva == null) {
            throw new IllegalArgumentException("Reserva no encontrada");
        }

        long personasReservadas = reservaQuery.contarComensales(reserva.getFechaHoraReserva()) - reserva.getNumeroComensales();
        if (personasReservadas + nuevosComensales > restaurantPolicy.capacidadMaxima()) {
            throw new IllegalStateException("Capacidad de personas excedida");
        }

        int mesasNecesarias = (int) Math.ceil((double) nuevosComensales / restaurantPolicy.comensalesPorMesa());

        long mesasReservadas = reservaQuery.obtenerMesasOcupadas(reserva.getFechaHoraReserva()) - reserva.getMesasReservadas();
    
        if (mesasReservadas + mesasNecesarias > restaurantPolicy.numeroMesas()) {
            throw new IllegalStateException("No hay suficientes mesas físicas para este cambio");
        }

        reserva.setNumeroComensales(nuevosComensales);
        reserva.setMesasReservadas(mesasNecesarias);
        
        transactionService.editarReserva(reserva);
    }

    public void cancelarReserva(String reservaId) {

        ReservaEntity reserva = reservaQuery.buscarPorId(reservaId);

        if (reserva == null) {
            throw new IllegalArgumentException("Reserva no encontrada");
        }
        
        reserva.setNumeroComensales(0);
        reserva.setMesasReservadas(0);
        reserva.setEstadoReserva("CANCELADA");
        transactionService.editarReserva(reserva);
    }
    
}
