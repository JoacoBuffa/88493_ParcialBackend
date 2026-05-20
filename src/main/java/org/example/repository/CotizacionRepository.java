package org.example.repository;

import jakarta.persistence.NoResultException;
import org.example.model.Cotizacion;

import java.util.List;
import java.util.stream.Stream;

public class CotizacionRepository extends Repository<Cotizacion, String> {

    public CotizacionRepository() {
        super();
    }

    @Override
    public Cotizacion getById(String moneda) {
        return this.manager.find(Cotizacion.class, moneda);
    }

    @Override
    public List<Cotizacion> getAll() {
        return this.manager
                .createQuery("SELECT c FROM Cotizacion c", Cotizacion.class)
                .getResultList();
    }

    @Override
    public Stream<Cotizacion> getAllStream() {
        return this.manager
                .createQuery("SELECT c FROM Cotizacion c", Cotizacion.class)
                .getResultStream();
    }

    public Cotizacion findByMoneda(String moneda) {
        try {
            return this.manager
                    .createQuery("""
                            SELECT c
                            FROM Cotizacion c
                            WHERE LOWER(c.moneda) = LOWER(:moneda)
                            """, Cotizacion.class)
                    .setParameter("moneda", moneda)
                    .getSingleResult();

        } catch (NoResultException e) {
            return null;
        }
    }

    public void deleteByMoneda(String moneda) {

        Cotizacion cotizacion = findByMoneda(moneda);

        if (cotizacion == null) {
            throw new RuntimeException("La cotización no existe");
        }

        delete(moneda);
    }
    public Cotizacion updateCotizacion(String moneda,
                                       Float tasaCambio) {

        Cotizacion cotizacion = getById(moneda);

        if (cotizacion == null) {
            throw new RuntimeException("La cotización no existe");
        }

        cotizacion.setTasaCambio(tasaCambio);

        update(cotizacion);

        return cotizacion;
    }
}