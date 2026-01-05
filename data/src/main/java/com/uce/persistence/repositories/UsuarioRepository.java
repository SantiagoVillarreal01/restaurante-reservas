package com.uce.persistence.repositories;

import com.uce.persistence.entities.UsuarioEntity;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.NoResultException;

@ApplicationScoped
public class UsuarioRepository extends GenericRepository<UsuarioEntity> {

    public UsuarioRepository() {
        super(UsuarioEntity.class);
    }

    public UsuarioEntity findByEmail(String email) {
        try{
            return em.createQuery(
                    "SELECT u FROM Usuario u WHERE u.email = :email", UsuarioEntity.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch(NoResultException e){
            return null;
        }
    }
}
