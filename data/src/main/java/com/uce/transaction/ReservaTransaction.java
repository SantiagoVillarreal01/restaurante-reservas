package com.uce.transaction;

import com.uce.persistence.entities.ReservaEntity;
import com.uce.persistence.entities.UsuarioEntity;
import com.uce.persistence.repositories.ReservaRepository;
import com.uce.persistence.repositories.UsuarioRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class ReservaTransaction {

    @Inject
    private EntityManager em;

    @Inject
    private UsuarioRepository usuarioRepository;

    @Inject
    private ReservaRepository reservaRepository;

    public void crearReservaConUsuario( UsuarioEntity usuario, ReservaEntity reserva) {
        try {
            em.getTransaction().begin();

            UsuarioEntity existente = usuarioRepository.findByEmail(usuario.getEmail());

            if (existente == null) {
                usuarioRepository.save(usuario);
                reserva.setUsuario(usuario);
            }else {
                reserva.setUsuario(em.merge(existente));
            }
            reservaRepository.save(reserva);
            em.getTransaction().commit();
            System.out.println("Reserva creada con éxito.");
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    
    public void editarReserva(ReservaEntity reserva) {
        try {
            em.getTransaction().begin();
            reservaRepository.update(reserva);
            em.getTransaction().commit();
            System.out.println("Reserva actualizada con éxito.");
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }
}
