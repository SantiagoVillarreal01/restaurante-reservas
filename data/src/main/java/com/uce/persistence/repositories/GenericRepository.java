package com.uce.persistence.repositories;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

public abstract class GenericRepository<T> {
    
    @Inject
    protected EntityManager em;

    private final Class<T> entityClass;

    protected GenericRepository(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public void save(T entity) {
            em.persist(entity);
    }

    public T findById(Object id) {
        return em.find(entityClass, id);   
    }

    public void delete(T entity) {
        em.remove(em.contains(entity) ? entity : em.merge(entity));
    }

    public void update(T entity) {
        em.merge(entity);
    }
}

