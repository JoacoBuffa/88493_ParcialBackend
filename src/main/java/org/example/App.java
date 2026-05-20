package org.example;

import jakarta.persistence.EntityManager;
import org.example.repository.DbContext;

public class App {

    public static void main(String[] args) {

        try {

            // Inicializa JPA + H2 + schema.sql + data.sql
            EntityManager em = DbContext
                    .getInstance()
                    .getManager();

            // Smoke test
            Long tarjetas = em.createQuery(
                    "SELECT COUNT(t) FROM Tarjeta t",
                    Long.class
            ).getSingleResult();

            Long consumos = em.createQuery(
                    "SELECT COUNT(c) FROM Consumo c",
                    Long.class
            ).getSingleResult();

            Long cotizaciones = em.createQuery(
                    "SELECT COUNT(c) FROM Cotizacion c",
                    Long.class
            ).getSingleResult();

            System.out.println("====================================");
            System.out.println("[OK] Base de datos inicializada");
            System.out.println("====================================");

            System.out.println("Tarjetas: " + tarjetas);
            System.out.println("Consumos: " + consumos);
            System.out.println("Cotizaciones: " + cotizaciones);

        } catch (Exception e) {

            System.err.println("[FAIL] Error inicializando la DB");

            e.printStackTrace();
        }
    }
}