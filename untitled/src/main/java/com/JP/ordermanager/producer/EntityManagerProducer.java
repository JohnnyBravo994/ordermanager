package com.JP.ordermanager.producer;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

@ApplicationScoped
public class EntityManagerProducer {

    private EntityManagerFactory emf;

    public EntityManagerProducer() {
        this.emf = Persistence.createEntityManagerFactory("orderPU");
    }

    @Produces
    @ApplicationScoped
    public EntityManager createEntityManager() {
        EntityManager em = emf.createEntityManager();
        // Start a transaction for the entire application
        em.getTransaction().begin();
        return em;
    }

    public void closeEntityManager(EntityManager em) {
        if (em != null && em.isOpen()) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().commit();
            }
            em.close();
        }
    }

    public void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}