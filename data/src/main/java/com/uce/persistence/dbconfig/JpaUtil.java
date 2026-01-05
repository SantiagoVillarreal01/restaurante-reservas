package com.uce.persistence.dbconfig;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@ApplicationScoped
public class JpaUtil {

    private EntityManagerFactory emf;
    private EntityManager em;

    @PostConstruct
    void init() {
        emf = Persistence.createEntityManagerFactory("restaurante_reservas_pu");
        em = emf.createEntityManager();
    }

    @Produces
    @ApplicationScoped
    public EntityManager getEntityManager() {
        return this.em;
    }

    @PreDestroy
    void close() {
        if (em != null && em.isOpen()) em.close();
        if (emf != null && emf.isOpen()) emf.close();
    }
}
