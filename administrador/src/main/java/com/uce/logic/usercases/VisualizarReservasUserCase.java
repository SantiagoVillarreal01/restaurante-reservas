package com.uce.logic.usercases;

import java.util.List;

import com.uce.persistence.entities.ReservaEntity;
import com.uce.persistence.query.ReservaQueryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class VisualizarReservasUserCase {

    @Inject
    private ReservaQueryService reservaQuery;

    public List<ReservaEntity> obtenerReservas() {
        return reservaQuery.obtenerReservas();
    }
    
}
