package org.example.repository;

import org.example.model.Consumo;
import org.example.model.Tarjeta;

import java.util.List;
import java.util.stream.Stream;

public class ConsumoRepository extends Repository<Consumo, Long> {

    public ConsumoRepository() {
        super();
    }

    @Override
    public Consumo getById(Long id) {
        return this.manager.find(Consumo.class, id);
    }

    @Override
    public List<Consumo> getAll() {
        return this.manager
                .createQuery("SELECT c FROM Consumo c", Consumo.class)
                .getResultList();
    }

    @Override
    public Stream<Consumo> getAllStream() {
        return this.manager
                .createQuery("SELECT c FROM Consumo c", Consumo.class)
                .getResultStream();
    }

    public List<Consumo> findByTarjeta(Tarjeta tarjeta) {
        return this.manager
                .createQuery("""
                        SELECT c
                        FROM Consumo c
                        WHERE c.tarjeta = :tarjeta
                        """, Consumo.class)
                .setParameter("tarjeta", tarjeta)
                .getResultList();
    }

    public List<Consumo> findByTarjetaAndPeriodo(Long idTarjeta, Integer mes, Integer anio) {
        return this.manager
                .createQuery("""
                        SELECT c
                        FROM Consumo c
                        WHERE c.tarjeta.id = :idTarjeta
                        AND c.mes = :mes
                        AND c.anio = :anio
                        """, Consumo.class)
                .setParameter("idTarjeta", idTarjeta)
                .setParameter("mes", mes)
                .setParameter("anio", anio)
                .getResultList();
    }


}