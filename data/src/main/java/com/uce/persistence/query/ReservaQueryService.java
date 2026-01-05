package com.uce.persistence.query;

import java.time.LocalDateTime;
import java.util.List;
import com.uce.persistence.entities.ReservaEntity;
import com.uce.persistence.repositories.ReservaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ReservaQueryService {

    @Inject
    private ReservaRepository reservaRepository;

    public long contarComensales(LocalDateTime fechaHora) {
        return reservaRepository.contarComensalesPorFechaHora(fechaHora);
    }

    public List<ReservaEntity> obtenerReservas() {
        return reservaRepository.findAll();
    }

    public ReservaEntity buscarPorId(String id) {
        return reservaRepository.findById(id);
    }

    public long obtenerMesasOcupadas(LocalDateTime fechaHora) {
        return reservaRepository.sumarMesasOcupadasPorFecha(fechaHora);
    }

}
