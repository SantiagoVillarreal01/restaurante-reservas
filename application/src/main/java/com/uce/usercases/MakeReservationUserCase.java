package com.uce.usercases;

import java.time.LocalDateTime;

import com.uce.impl.RestaurantPolicy;
import com.uce.persistence.entities.ReservaEntity;
import com.uce.persistence.entities.UsuarioEntity;
import com.uce.persistence.query.ReservaQueryService;
import com.uce.services.EmailService;
import com.uce.transaction.ReservaTransaction;
import com.uce.util.UUIDGenerator;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MakeReservationUserCase {

    @Inject
    private ReservaQueryService reservaQuery;

    @Inject
    private ReservaTransaction transactionService;

    @Inject
    private RestaurantPolicy restaurantPolicy;

    @Inject
    private EmailService emailService;

    public String makeReservation(String nombre, String apellido, String email, LocalDateTime fechaReserva, int numeroComensales) {

        if (numeroComensales <= 0 || email == null) {
            throw new IllegalArgumentException("Datos inválidos");
        }

        int mesasNecesarias = (int)Math.ceil((double)numeroComensales / restaurantPolicy.comensalesPorMesa());

        long mesasOcupadas = reservaQuery.obtenerMesasOcupadas(fechaReserva);

        if (mesasOcupadas + mesasNecesarias > restaurantPolicy.numeroMesas()) {
        throw new IllegalStateException("No hay suficientes mesas disponibles para " + numeroComensales + " personas.");
        }

        long personasReservadas = reservaQuery.contarComensales(fechaReserva);
        
        if (personasReservadas + numeroComensales > restaurantPolicy.capacidadMaxima()) {
            throw new IllegalStateException("Capacidad del restaurante excedida");
        }

        UsuarioEntity usuario = UsuarioEntity.builder()
                .userId(UUIDGenerator.generateUUID())
                .nombre(nombre)
                .apellido(apellido)
                .email(email)
                .build();

        ReservaEntity reserva = ReservaEntity.builder()
                .reservaId(UUIDGenerator.generateUUID())
                .fechaHoraReserva(fechaReserva)
                .estadoReserva("CONFIRMADA")
                .mesasReservadas(mesasNecesarias)
                .numeroComensales(numeroComensales)
                .build();

        transactionService.crearReservaConUsuario(usuario, reserva);
    /* */
        try {
              emailService.sendEmail(email, reserva.getReservaId());
          } catch (Exception e) {
            System.err.println("Reserva creada, pero el correo falló");
        }
    

        return reserva.getReservaId();
    }
}
