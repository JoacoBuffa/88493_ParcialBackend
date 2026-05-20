package org.example.repository;

import jakarta.persistence.NoResultException;
import org.example.model.Tarjeta;

import java.util.List;
import java.util.stream.Stream;

public class TarjetaRepository extends Repository<Tarjeta, Long> {

    public TarjetaRepository() {
        super();
    }

    @Override
    public Tarjeta getById(Long id) {
        return this.manager.find(Tarjeta.class, id);
    }

    @Override
    public List<Tarjeta> getAll() {
        return this.manager
                .createQuery("SELECT t FROM Tarjeta t", Tarjeta.class)
                .getResultList();
    }

    @Override
    public Stream<Tarjeta> getAllStream() {
        return this.manager
                .createQuery("SELECT t FROM Tarjeta t", Tarjeta.class)
                .getResultStream();
    }

    public Tarjeta findByNumero(String numero) {
        try {
            return this.manager
                    .createQuery("""
                            SELECT t
                            FROM Tarjeta t
                            WHERE t.numero = :numero
                            """, Tarjeta.class)
                    .setParameter("numero", numero)
                    .getSingleResult();

        } catch (NoResultException e) {
            return null;
        }
    }

    public List<Tarjeta> findByTitular(String titular) {
        return this.manager
                .createQuery("""
                        SELECT t
                        FROM Tarjeta t
                        WHERE LOWER(t.titular) LIKE LOWER(:titular)
                        """, Tarjeta.class)
                .setParameter("titular", "%" + titular + "%")
                .getResultList();
    }



}