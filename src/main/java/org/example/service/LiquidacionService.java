package org.example.service;

import org.example.model.Consumo;
import org.example.model.Liquidacion;
import org.example.model.Tarjeta;
import org.example.repository.LiquidacionRepository;

import java.util.List;
import java.util.stream.Stream;

public class LiquidacionService {

    private final LiquidacionRepository liquidacionRepository;

    private final TarjetaService tarjetaService;

    private final ConsumoService consumoService;

    public LiquidacionService() {

        this.liquidacionRepository = new LiquidacionRepository();

        this.tarjetaService = new TarjetaService();

        this.consumoService = new ConsumoService();
    }

    public Liquidacion generarLiquidacion(String numeroTarjeta,
                                          Integer mes,
                                          Integer anio) {

        Tarjeta tarjeta = tarjetaService.buscarPorNumero(numeroTarjeta);
        if (tarjeta == null) {
            throw new RuntimeException("La tarjeta no existe");
        }

        Long idTarjeta = tarjeta.getId();
        Liquidacion existente = liquidacionRepository
                .findByTarjetaAndPeriodo(idTarjeta, mes, anio);

        if (existente != null) {
            throw new RuntimeException("La liquidación ya existe");
        }



        List<Consumo> consumos = consumoService
                .obtenerConsumosPorPeriodo(numeroTarjeta, mes, anio);

        Float totalConsumos = consumos.stream()
                .map(consumo ->
                        consumo.getMonto() *
                                consumo.getMoneda().getTasaCambio()
                )
                .reduce(0f, Float::sum);

        // EJEMPLO SIMPLE DE IMPUESTO
        Float totalImpuestos = totalConsumos * 0.21f;

        // EJEMPLO SIMPLE DE DESCUENTO
        Float totalDescuentos = calcularDescuentos(consumos);

        Float totalAPagar =
                totalConsumos +
                        totalImpuestos -
                        totalDescuentos;

        Liquidacion liquidacion = new Liquidacion();

        liquidacion.setTarjeta(tarjeta);
        liquidacion.setMes(mes);
        liquidacion.setAnio(anio);

        liquidacion.setTotalConsumos(totalConsumos);
        liquidacion.setTotalImpuestos(totalImpuestos);
        liquidacion.setTotalDescuentos(totalDescuentos);
        liquidacion.setTotalAPagar(totalAPagar);

        liquidacionRepository.add(liquidacion);

        return liquidacion;
    }

    private Float calcularDescuentos(List<Consumo> consumos) {

        Float descuentos = 0f;

        for (Consumo consumo : consumos) {

            Float montoPesos =
                    consumo.getMonto() *
                            consumo.getMoneda().getTasaCambio();

            // EJEMPLO:
            // 5% descuento supermercados

        }

        return descuentos;
    }

    public List<Liquidacion> obtenerTodas() {
        return liquidacionRepository.getAll();
    }

    public Stream<Liquidacion> obtenerTodasStream() {
        return liquidacionRepository.getAllStream();
    }

    public Liquidacion actualizarLiquidacion(String nroTarjeta,
                                             Integer mes,
                                             Integer anio)
    {
        Tarjeta tarjeta = tarjetaService.buscarPorNumero(nroTarjeta);
        if (tarjeta == null) {
            throw new RuntimeException("La tarjeta no existe");
        }

        Long idTarjeta = tarjeta.getId();
        Liquidacion liquidacion = liquidacionRepository.findByTarjetaAndPeriodo(idTarjeta, mes, anio);

                if (liquidacion == null)
                {
                    throw new RuntimeException("No se encontraron liquidaciones para la tarjeta " + nroTarjeta);

                }
                else {

                    liquidacion.setAnio(anio);
                    liquidacion.setMes(mes);
                    liquidacionRepository.update(liquidacion);
                    return liquidacion;
                }

    }

    public Liquidacion obtenerLiquidacion(String numeroTarjeta,Integer mes,Integer anio)
    {
        System.out.println("NUMERO INGRESADO: [" + numeroTarjeta + "]");
        Long idTarjeta = tarjetaService.buscarIdPorNumero(numeroTarjeta);
        System.out.println("ID TARJETA: " + idTarjeta);

        if (idTarjeta == null) {
            throw new RuntimeException("La tarjeta no existe");
        }
        Liquidacion liquidacion = liquidacionRepository.findByTarjetaAndPeriodo(idTarjeta, mes, anio);

        return liquidacion;
    }


}