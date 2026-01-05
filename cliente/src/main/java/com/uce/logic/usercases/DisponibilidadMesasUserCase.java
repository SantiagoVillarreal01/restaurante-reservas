package com.uce.logic.usercases;

import java.time.LocalDateTime;

import com.uce.impl.RestaurantPolicy;
import com.uce.persistence.query.ReservaQueryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DisponibilidadMesasUserCase {

    @Inject
    private ReservaQueryService reservaQuery;

    @Inject
    private RestaurantPolicy restaurantPolicy;

    public int consultarMesasDisponibles(LocalDateTime fechaHora) {

        long mesasOcupadas = reservaQuery.obtenerMesasOcupadas(fechaHora);

        int disponibles = restaurantPolicy.numeroMesas() - (int) mesasOcupadas;

        return Math.max(disponibles, 0);
    }
    
}
