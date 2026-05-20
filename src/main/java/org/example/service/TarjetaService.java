package org.example.service;

import org.example.model.Tarjeta;
import org.example.repository.TarjetaRepository;

import java.util.List;
import java.util.stream.Stream;

public class TarjetaService {

    private final TarjetaRepository tarjetaRepository;

    public TarjetaService() {

        this.tarjetaRepository = new TarjetaRepository();
    }

    public Tarjeta crearTarjeta(String numero,
                                String titular,
                                Float limiteCredito) {

        Tarjeta existente = tarjetaRepository.findByNumero(numero);

        if (existente != null) {
            throw new RuntimeException("Ya existe una tarjeta con ese número");
        }

        Tarjeta tarjeta = new Tarjeta();

        tarjeta.setNumero(numero);
        tarjeta.setTitular(titular);
        tarjeta.setLimiteCredito(limiteCredito);

        tarjetaRepository.add(tarjeta);

        return tarjeta;
    }

    public Tarjeta buscarPorNumero(String numero) {
        return tarjetaRepository.findByNumero(numero);
    }

    public Long buscarIdPorNumero (String numero) {
        Tarjeta tarjeta = tarjetaRepository.findByNumero(numero);

        if(tarjeta == null)
        {
            throw new RuntimeException("No se encontro la tarjeta buscada" + tarjeta);
        }

       return tarjeta.getId();
    }

    public Tarjeta buscarPorId(Long id) {
        return tarjetaRepository.getById(id);
    }

    public List<Tarjeta> obtenerTodas() {
        return tarjetaRepository.getAll();
    }
    public Stream<Tarjeta> obtenerTodasStream() {

        return tarjetaRepository
                .getAllStream();
    }
}

