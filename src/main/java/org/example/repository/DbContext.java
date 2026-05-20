package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DbContext {

    private static DbContext instance = null;

    private final EntityManagerFactory emf;
    private final EntityManager manager;

    private DbContext() {

        this.emf = Persistence.createEntityManagerFactory("TarjetasPU");

        this.manager = emf.createEntityManager();
    }

    public static DbContext getInstance() {

        if (instance == null) {
            instance = new DbContext();
        }

        return instance;
    }

    public EntityManager getManager() {
        return manager;
    }

    public void close() {

        if (manager.isOpen()) {
            manager.close();
        }

        if (emf.isOpen()) {
            emf.close();
        }
    }
}