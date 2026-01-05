package com.uce.persistence.repositories;

import java.time.LocalDateTime;
import java.util.List;

import com.uce.persistence.entities.ReservaEntity;
import com.uce.persistence.entities.UsuarioEntity;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReservaRepository extends GenericRepository<ReservaEntity> {

    public ReservaRepository() {
        super(ReservaEntity.class);
    }

    public List<ReservaEntity> findAll() {
        return em.createQuery(
            "SELECT r FROM Reserva r ORDER BY r.fechaHoraReserva",
            ReservaEntity.class
        ).getResultList();
    }

    public long contarComensalesPorFechaHora(LocalDateTime fechaHora) {
        return em.createQuery(
            """
            SELECT COALESCE(SUM(r.numeroComensales), 0)
            FROM Reserva r
            WHERE r.fechaHoraReserva = :fechaHora
            """,
            Long.class
        )
        .setParameter("fechaHora", fechaHora)
        .getSingleResult();
    }

    public List<ReservaEntity> findByUsuario(UsuarioEntity usuario) {
        return em.createQuery(
            """
            SELECT r
            FROM Reserva r
            WHERE r.usuario = :usuario
            """,
            ReservaEntity.class
        )
        .setParameter("usuario", usuario)
        .getResultList();
    }

    public List<ReservaEntity> findByUserByEmail(String email) {
        return em.createQuery(
            """
            SELECT r
            FROM Reserva r
            WHERE r.usuario.email = :email
            ORDER BY r.fechaHoraReserva
            """,
            ReservaEntity.class
        )
        .setParameter("email", email)
        .getResultList();
    }

    public long sumarMesasOcupadasPorFecha(LocalDateTime fechaHora) {
        return em.createQuery(
            "SELECT COALESCE(SUM(r.mesasReservadas), 0) FROM Reserva r WHERE r.fechaHoraReserva = :fecha", 
            Long.class)
            .setParameter("fecha", fechaHora)
            .getSingleResult();
    }
}

