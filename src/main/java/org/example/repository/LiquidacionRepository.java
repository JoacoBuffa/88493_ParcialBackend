package org.example.repository;

import jakarta.persistence.NoResultException;
import org.example.model.Liquidacion;

import java.util.List;
import java.util.stream.Stream;

public class LiquidacionRepository extends Repository<Liquidacion, Long> {

    public LiquidacionRepository() {
        super();
    }

    @Override
    public Liquidacion getById(Long id) {
        return this.manager.find(Liquidacion.class, id);
    }

    @Override
    public List<Liquidacion> getAll() {
        return this.manager
                .createQuery("SELECT l FROM Liquidacion l", Liquidacion.class)
                .getResultList();
    }

    @Override
    public Stream<Liquidacion> getAllStream() {
        return this.manager
                .createQuery("SELECT l FROM Liquidacion l", Liquidacion.class)
                .getResultStream();
    }

    public List<Liquidacion> findByIdTarjeta(Long idTarjeta) {
        return this.manager
                .createQuery("""
                        SELECT l
                        FROM Liquidacion l
                        WHERE l.tarjeta.id = :idTarjeta
                        """, Liquidacion.class)
                .setParameter("idTarjeta", idTarjeta)
                .getResultList();
    }

    public Liquidacion findByNroTarjeta(String numeroTarjeta) {

        return this.manager
                .createQuery("""
                    SELECT l
                    FROM Liquidacion l
                    WHERE l.tarjeta.numero = :numeroTarjeta
                    """, Liquidacion.class)
                .setParameter("numeroTarjeta", numeroTarjeta)
                .getSingleResult();
    }

    public Liquidacion findByTarjetaAndPeriodo(Long idTarjeta, Integer mes, Integer anio) {

        try {
            return this.manager
                    .createQuery("""
                            SELECT l
                            FROM Liquidacion l
                            WHERE l.tarjeta.id = :idTarjeta
                            AND l.mes = :mes
                            AND l.anio = :anio
                            """, Liquidacion.class)
                    .setParameter("idTarjeta", idTarjeta)
                    .setParameter("mes", mes)
                    .setParameter("anio", anio)
                    .getSingleResult();

        } catch (NoResultException e) {
            return null;
        }
    }

    public void deleteById(Long id) {

        Liquidacion liquidacion = getById(id);

        if (liquidacion == null) {
            throw new RuntimeException("La liquidación no existe");
        }

        delete(id);
    }



}