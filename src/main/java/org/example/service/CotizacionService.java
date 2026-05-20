package org.example.service;

import org.example.model.Consumo;
import org.example.model.Cotizacion;
import org.example.repository.CotizacionRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class CotizacionService {

    private final CotizacionRepository cotizacionRepository;

    private final Map<String, Cotizacion> cotizaciones;

    public CotizacionService() {

        this.cotizacionRepository = new CotizacionRepository();

        this.cotizaciones = new HashMap<>();
    }

    public Cotizacion getCotizacion(String moneda) {

        if (moneda == null || moneda.isBlank()) {
            return null;
        }

        moneda = moneda.toUpperCase();

        // CACHE
        if (cotizaciones.containsKey(moneda)) {
            return cotizaciones.get(moneda);
        }

        // DB
        Cotizacion cotizacion = cotizacionRepository.findByMoneda(moneda);

        if (cotizacion != null) {
            cotizaciones.put(moneda, cotizacion);
        }

        return cotizacion;
    }

    public Float convertirAPesos(Float monto, String moneda) {

        Cotizacion cotizacion = getCotizacion(moneda);

        if (cotizacion == null) {
            throw new RuntimeException("No existe cotización para moneda: " + moneda);
        }

        return monto * cotizacion.getTasaCambio();
    }

    public Stream<Cotizacion> obtenerTodosStream() {
        return cotizacionRepository.getAllStream();
    }

    public Cotizacion actualizarCotizacion(String moneda, Float tasaCambio)
    {
        Cotizacion cotizacion = cotizacionRepository.findByMoneda(moneda);

        if (cotizacion == null) {
        throw new RuntimeException("No existe esa cotizacion para moneda " + moneda);
        }
        else
        {

            cotizacion.setTasaCambio(tasaCambio);
        }

        cotizacionRepository.update(cotizacion);
        return cotizacion;

    }

    public Cotizacion eliminarCotizacion (String moneda) {
        Cotizacion cotizacion = cotizacionRepository.findByMoneda(moneda);

        if (cotizacion == null) {
            throw new RuntimeException("No existe esa cotizacion para moneda " + moneda);
        } else {

            return  cotizacionRepository.delete(moneda);
        }

    }



}